
function hide(id) {
  document.getElementById(id).style.display = 'none';
}

function show(id) {
  document.getElementById(id).style.display = 'block';
}

function updateClock() {
  document.getElementById('clock').textContent =
    new Date().toLocaleTimeString([], {
      hour: '2-digit',
      minute: '2-digit'
    });
}

updateClock();
setInterval(updateClock, 1000);

let topLayer = 10;

document.querySelectorAll('.window').forEach(window => {
  const bar = window.querySelector('.bar');

  bar.addEventListener('pointerdown', event => {
    if (event.target.tagName === 'BUTTON') return;

    const rect = window.getBoundingClientRect();
    const startX = event.clientX - rect.left;
    const startY = event.clientY - rect.top;

    window.style.zIndex = ++topLayer;

    bar.setPointerCapture(event.pointerId);

    bar.onpointermove = move => {
      window.style.left = (move.clientX - startX) + 'px';
      window.style.top = (move.clientY - startY) + 'px';
      window.style.right = 'auto';
      window.style.bottom = 'auto';
    };

    bar.onpointerup = () => {
      bar.onpointermove = null;
    };
  });
});
