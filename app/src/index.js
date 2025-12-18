import './index.scss';
import { createRoot } from 'react-dom/client';
import React, { StrictMode } from 'react';
import { App } from './App';

let container = document.getElementsByTagName('app-root')[0];
let root = createRoot(container)
root.render(
  <StrictMode>
    <App />
  </StrictMode>
);
