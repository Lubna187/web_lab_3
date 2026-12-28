'use strict';

const form = document.getElementById('form');   // only on the form page
const plot = document.getElementById('plot');
const boxes = document.querySelectorAll('input[name="r"]');

function selectedR() {
    const box = document.querySelector('input[name="r"]:checked');
    return box ? box.value : null;
}

function showMessage(text) {
    document.getElementById('message').textContent = text;
}

/* Draws the points of the table. On the form page only points of the chosen R. */
function drawPoints() {
    if (!plot) return;
    const group = document.getElementById('points');
    group.replaceChildren();
    document.querySelectorAll('tr[data-x]').forEach(row => {
        const d = row.dataset;
        if (form && d.r !== selectedR()) return;
        const dot = document.createElementNS('http://www.w3.org/2000/svg', 'circle');
        dot.setAttribute('cx', 150 + d.x / d.r * 100);
        dot.setAttribute('cy', 150 - d.y / d.r * 100);
        dot.setAttribute('r', 4);
        dot.setAttribute('class', d.hit === 'true' ? 'hit' : 'miss');
        group.appendChild(dot);
    });
}

/* Returns an error text, or null if the value is correct. */
function checkNumber(name, value, min, max) {
    const text = value.trim().replace(',', '.');
    if (text.length > 20 || !/^-?\d+(\.\d+)?$/.test(text)) return name + ' должен быть числом';
    // Number() would round 3.0000000000000000001 to 3, so look at the digits too
    const [whole, fraction = ''] = text.split('.');
    const onBorder = /[1-9]/.test(fraction);
    const tooSmall = Number(text) < min || (onBorder && Number(whole) === min);
    const tooBig = Number(text) > max || (onBorder && Number(whole) === max);
    return tooSmall || tooBig ? `${name} должен быть от ${min} до ${max}` : null;
}

if (form) {
    // behaves like "only one checkbox": choosing one clears the others
    boxes.forEach(box => box.addEventListener('change', () => {
        if (box.checked) boxes.forEach(other => { if (other !== box) other.checked = false; });
        localStorage.setItem('r', selectedR() || '');
        showMessage('');
        drawPoints();
    }));

    // keep the chosen R after returning from the result page
    boxes.forEach(box => box.checked = box.value === localStorage.getItem('r'));

    form.addEventListener('submit', event => {
        const error = checkNumber('X', document.getElementById('x').value, -5, 3)
            || checkNumber('Y', document.getElementById('y').value, -5, 5)
            || (selectedR() ? null : 'Выберите радиус R');
        if (error) {
            event.preventDefault();
            showMessage(error);
        }
    });

    plot.addEventListener('click', event => {
        const r = selectedR();
        if (!r) {
            showMessage('Невозможно определить координаты: сначала выберите R');
            return;
        }
        // screen coordinates -> SVG coordinates -> coordinates of the task
        const point = new DOMPoint(event.clientX, event.clientY)
            .matrixTransform(plot.getScreenCTM().inverse());
        const hidden = document.createElement('form');
        hidden.method = 'post';
        hidden.action = form.action;
        const data = {
            x: ((point.x - 150) / 100 * r).toFixed(4),
            y: ((150 - point.y) / 100 * r).toFixed(4),
            r: r,
            source: 'graph'
        };
        for (const [name, value] of Object.entries(data)) {
            const input = document.createElement('input');
            input.type = 'hidden';
            input.name = name;
            input.value = value;
            hidden.appendChild(input);
        }
        document.body.appendChild(hidden);
        hidden.submit();
    });
}

document.querySelectorAll('.time').forEach(cell => {
    cell.textContent = new Date(Number(cell.dataset.time)).toLocaleString('ru-RU');
});

drawPoints();
