# space-ui

[![tests](https://img.shields.io/github/actions/workflow/status/spacegangster/space-ui/tests.yml?branch=master&label=tests)](https://github.com/spacegangster/space-ui/actions/workflows/tests.yml)
[![stars](https://img.shields.io/github/stars/spacegangster/space-ui?style=flat&label=stars&color=555)](https://github.com/spacegangster/space-ui/stargazers)

A design system and a set of components for ClojureScript, built around light. Panes of tinted glass lie on a
gradient, and what you point at, edit or choose lights up. It is written with Reagent and Garden, and the interface of
[Lightpad](https://lightpad.ai) is made of it.

**[See the cards](https://spacegangster.github.io/space-ui/)**, all of them live, on five grounds.


## What is in it

| | where |
|---|---|
| Colours, ink and paper, the light on a pane | `space-ui.style.color-core` |
| How clear a pane may be over a gradient, so that its text still reads | `space-ui.style.panes` |
| Spacing, type, corners and shadows, motion | `space-ui.style.spacings`, `font-config`, `core-styles`, `motion` |
| Buttons, links, the burger | `space-ui.button`, `link`, `burger` |
| Text, select, pills, switch, dates, colour | `space-ui.inputs.*` |
| Checkbox, progress bar | `space-ui.inputs.checkbox`, `space-ui.progress-bar` |
| A checkbox that is a lamp | `space-ui.bulb` |
| What opens under a row | `space-ui.fold` |
| Icons | `space-ui.icons`; `:icon/line :line/fine` or `:line/bold` gives the set drawn in one hand |
| Working with Garden, the DOM and class names | `space-ui.primitives`, `util.dom`, `bem` |

What is `.cljc` can also be drawn by a server with Hiccup: icons, buttons, links, the burger, the checkbox and the
progress bar. Call the function there, `(btn/plain {…})`, since Hiccup takes no component in a vector. The website of
Lightpad is made that way.

It holds no parts of Lightpad itself, such as its notes or its calendar.


## Use

With `deps.edn`, by the commit you want:

```clj
{:deps {io.github.spacegangster/space-ui {:git/sha "…"}}}
```

From npm it needs `react` and `react-dom` 17, and `tinycolor2`.

Put the styles on the page once. Then require a namespace and use its `face`:

```clj
(ns app.views.form
  (:require [space-ui.button :as btn]
            [space-ui.inputs.text :as text]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.sheet :as sheet]))

(defn form [user]
  (let [pane-style :pane-style/light-on-dark]
    [:div {:style {:min-height  "100vh"
                   :padding     "64px 16px"
                   :box-sizing  "border-box"
                   :font-family "system-ui"
                   :background  "linear-gradient(160deg, hsl(205, 38%, 24%), hsl(38, 22%, 56%))"}}
     [:style sheet/css]
     [:form {:class (cs/calc-pane-class pane-style)
             :style {:display "flex" :gap "16px" :padding "24px"}}
      [text/face
       {:comp/value            (:user/name user)
        :comp/css-class        (cs/calc-input-class pane-style :input.type/text)
        :comp/on-change--value save-name!}]
      [btn/cta-blue {:btn/label "Save" :comp/pane-style pane-style}]]]))
```

`:pane-style/light-on-dark` is a light pane for a deep gradient, `:pane-style/dark-on-light` a dark one for a pale
gradient.


## The rules it follows

- **Light, not lines.** A pane that is pointed at, edited or chosen has a light laid over it. It gets no border and never
  turns darker.
- **One ink.** What stands on a pane takes its colour from the pane, `(cc/->ink 0.75)`, so one rule serves both kinds.
- **A grid of 8**, or its half.
- **Glow, not a ring**, for the pointer and for the keyboard. Bare words and icons go from 0.7 to 0.95 instead.
- **Blue is for the one thing to do.** What is chosen is clear glass.
- **What opens also closes**: it goes back the way it came. With reduced motion it stands still.


## Why

- Components take one map, with namespaced keys: `:comp/label`, `:btn/on-click`. They grep to their owner.
- Styles are data too, next to the component they belong to.


## Work on it

```bash
npm install
npm run cards     # http://localhost:8790, follows your edits
npm run page      # writes the page for GitHub Pages to docs/
```

```bash
npm test                    # the tests in JavaScript
clojure -M:test             # the same on the JVM, and what a server draws
bash cards/check-page.sh    # after npm run page: does every card appear in a browser
```

GitHub runs all three after every push.

`?card=checkbox` shows one card alone, `?ground=salt` lays it on another ground.

The code is developed inside Lightpad and copied here, so a change made here has to be taken over there. Lightpad has more tests of it, in a browser. What changed: [changelog.md](changelog.md).


## Support

I'm using it myself for my projects.

BTC 1EzwGRMQwZy8hooLJL2X2QfhTZfpk4xhPD
ETH 0x9B714c5e3FF1b4a52f937A831d61e88a0D4A95E0

A subscription to [Lightpad](https://lightpad.ai) supports it too.


## License

MIT, see [LICENSE](LICENSE), but for some icons and the artistic components. The components are under
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), please name the author:

- `src/space_ui/glitch_logo.cljc`
- `src/space_ui/perspective_oscillator.cljc`
- `src/space_ui/isometric_preloader.cljc`
- `src/space_ui/pulsating_frames.cljc`
- `src/space_ui/pulsating_frames_2.cljc`

Some of the older icons were made after icons from the Noun Project and are under
[CC BY 3.0](https://creativecommons.org/licenses/by/3.0/). Their authors are named in [credits.md](credits.md).
