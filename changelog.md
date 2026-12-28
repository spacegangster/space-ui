# Changes

# 2026-12-28 Monday, 1.2.0
- fold : once open it no longer cuts the glow of what is in it
- util/popover-place : :within, an element whose left and right edges count instead of the anchor's
- ui-logic/user-intents : Command or Control with J and K, one down and one up
- tests : they come along and run on GitHub after every push
- cards : the page says what this is, and links to the code
- icons/set-look! : the line of all icons of an app, set once; :icon/fitted? draws an icon as big as its older drawing
- icons : a line of nil counts as none given, so an icon button takes the app's

# 2026-12-27 Sunday, 1.1.0
- icons : :icon/line, :line/fine or :line/bold, draws an icon in one hand with all the others; 32 of them are drawn anew for it
- icons-older : the drawings a name gives without a line, in a file of their own; the cards don't show them
- credits.md : names the authors of the older icons that were made after the Noun Project's

# 2026-12-27 Sunday, 1.0.1
- button : on a light pane the blue one is paler, so its dark text reads; on a dark pane it is as it was
- cards : the menu marks the section in view

# 2026-12-27 Sunday, 1.0.0
The design system of Lightpad's new interface moved in.
- style/color-core, panes, spacings, font-config, core-styles, form-styles, motion : colours, ink and paper, the light on a pane, measures, type
- icons : the icons and what draws them; style/icons : their sizes
- button, link, burger : new ones, for panes; a server can draw them
- inputs/checkbox, progress-bar : new, taken out of Lightpad's tasks. A server can draw them
- bulb, fold : new
- inputs/checkbox-switch, select-multiple, radio-pill-group, date-time-2 and more inputs : new since 2022
- style/sheet : all the styles as one text
- cards : dev cards, and the page made of them
- requires no namespace that isn't here any more
- burger : it takes the ink of its pane
- gone : photo-gallery, it was of one website; form_line, form/line is the same with more in it

# 2020-04-11 Samedi
- Add a progress bar and a couple of status indicators
# 2021-01-13 Mercredi
- Add burger, timezones, lots of tiny components
# 2021-01-29 Vendredi
- improve btn, remove old style link


# 2021-10-18 Lundi
- more components features, better parsing and focus handling
- comments
- use local functions
- add tinycolor2 js dep


# 2021-11-07 Dimanche
- improve components docs

# 2022-05-28 Samedi
- contenteditable : streamline, formatting
- util/dom : element path calc now accounts for react events; + a few other functions
- primitives : add translate-xy
- style/constants : media queries, docstrings, step-x alias for dim-step-x-px
- tiny/link : remove reach goal, formatting
- inputs/text : add support for async validation fn
- form/line : add support for async validation fn; add validation output
