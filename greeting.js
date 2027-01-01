(() => {
  const greeting = new Audio('./greeting.ogg');
  greeting.preload = 'auto';

  const play = () => {
    greeting.play().then(() => {
      window.removeEventListener('pointerdown', playOnGesture);
      window.removeEventListener('keydown', playOnGesture);
    }).catch(() => {});
  };
  const playOnGesture = () => play();

  play();
  window.addEventListener('pointerdown', playOnGesture, { once: true });
  window.addEventListener('keydown', playOnGesture, { once: true });
})();
