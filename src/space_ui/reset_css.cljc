(ns space-ui.reset-css)

(def reset
  "html, body, div, span, applet, object, iframe,
  h1, h2, h3, h4, h5, h6, p, blockquote, pre,
  a, abbr, acronym, address, big, cite, code,
  del, dfn, em, img, ins, kbd, q, s, samp,
  small, strike, strong, sub, sup, tt, var,
  b, u, i, center,
  dl, dt, dd, ol, ul, li,
  fieldset, form, label, legend,
  table, caption, tbody, tfoot, thead, tr, th, td,
  article, aside, canvas, details, embed,
  figure, figcaption, footer, header, hgroup,
  menu, nav, output, ruby, section, summary,
  time, mark, audio, video, button, input, textarea {
    margin: 0;
    background: none;
    padding: 0;
    border: 0;
    font-size: 100%;
    box-sizing: border-box;
    font: inherit;
    vertical-align: baseline;
    border-radius: 2px;
  }
  button {
    letter-spacing: inherit;
  }
  html, body, #root {
    line-height: 1;
    border-radius: 0;
  }
  ol, ul {
    list-style: none;
  }
  blockquote, q {
    quotes: none;
  }
  blockquote:before, blockquote:after,
  q:before, q:after {
    content: '';
    content: none;
  }
  table {
    border-collapse: collapse;
    border-spacing: 0;
  }

  a, input, label, button, ::placeholder {
    border: none;
    outline: none;
    background: none;
    color: inherit;
    text-decoration: none;
    font-size: inherit;
    border-radius: 2px;
    letter-spacing: inherit;
  }

  h1 {
    font-size: 36px;
    font-weight: 200;
    line-height: 2;
  }

  h2 {
    font-size: 30px;
    font-weight: 200;
    line-height: 2;
  }

  h3 {
    font-size: 24px;
    font-weight: 300;
    line-height: 2;
  }

  h4 {
    font-size: 20px;
    font-weight: 400;
    line-height: 2;
  }

  h5 {
    font-size: 16px;
    font-weight: 600;
    line-height: 2;
  }

  h6 {
    font-size: 14px;
    font-weight: 800;
    line-height: 2;
  }

  body {
    line-height: 1.5;
  }")
