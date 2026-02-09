const COLORS = [
  '#ffd56a',
  '#f5c64b',
  '#ffb347',
  '#fff1b3',
  '#ff8c61'
];

function randomRange(min, max) {
  return Math.random() * (max - min) + min;
}

export function createFireworks(canvas) {
  const ctx = canvas.getContext('2d');
  let width = canvas.clientWidth;
  let height = canvas.clientHeight;
  let animationId;
  const bursts = [];

  function resize() {
    width = canvas.clientWidth;
    height = canvas.clientHeight;
    canvas.width = Math.floor(width * window.devicePixelRatio);
    canvas.height = Math.floor(height * window.devicePixelRatio);
    ctx.scale(window.devicePixelRatio, window.devicePixelRatio);
  }

  function createBurst() {
    const x = randomRange(width * 0.1, width * 0.9);
    const y = randomRange(height * 0.15, height * 0.55);
    const count = Math.floor(randomRange(22, 42));
    const color = COLORS[Math.floor(Math.random() * COLORS.length)];
    const particles = [];

    for (let i = 0; i < count; i += 1) {
      const angle = (Math.PI * 2 * i) / count;
      const speed = randomRange(1.2, 3.8);
      particles.push({
        x,
        y,
        vx: Math.cos(angle) * speed,
        vy: Math.sin(angle) * speed,
        alpha: 1,
        radius: randomRange(1.5, 3.2)
      });
    }

    bursts.push({ particles, color });
  }

  function update() {
    ctx.clearRect(0, 0, width, height);

    if (Math.random() < 0.045) {
      createBurst();
    }

    for (let i = bursts.length - 1; i >= 0; i -= 1) {
      const burst = bursts[i];
      ctx.fillStyle = burst.color;
      for (let j = burst.particles.length - 1; j >= 0; j -= 1) {
        const p = burst.particles[j];
        p.x += p.vx;
        p.y += p.vy;
        p.vy += 0.01;
        p.alpha -= 0.012;

        if (p.alpha <= 0) {
          burst.particles.splice(j, 1);
          continue;
        }

        ctx.globalAlpha = p.alpha;
        ctx.beginPath();
        ctx.arc(p.x, p.y, p.radius, 0, Math.PI * 2);
        ctx.fill();
      }

      if (!burst.particles.length) {
        bursts.splice(i, 1);
      }
    }

    ctx.globalAlpha = 1;
    animationId = requestAnimationFrame(update);
  }

  resize();
  update();
  window.addEventListener('resize', resize);

  return () => {
    cancelAnimationFrame(animationId);
    window.removeEventListener('resize', resize);
  };
}
