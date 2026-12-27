(ns space-ui.icons
  "The icons of the interface and what draws them:
  [icon :icons/close] -> <div class=svg-icon svg-icon--close><svg>…</svg></div>
  An icon of your own is passed as hiccup in place of the name."
  (:require [clojure.walk :as walk]
            [space-ui.bem :as bem]))


;;;; Filled ;;;;

(def add
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 217.77 217.78"}
   [:polyline {:points "108.88 213.78 108.88 108.89 108.88 4" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "213.77 108.89 108.88 108.89 4 108.89" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def add-tag
  [:svg
   {:y               "0px", :x "0px",
    :fill            "none",
    :stroke-linejoin "round",
    :xmlns           "http://www.w3.org/2000/svg",
    :stroke-linecap  "round",
    :stroke-width    "8",
    :version         "1.1",
    :viewBox         "0 0 199.6 187.1"}
   [:path
    {:d
     "M139.3,182H60.2c-10.1,0-18.2-8.2-18.2-18.2V43.1c0-6.9,3.9-13.2,10.1-16.3L91.6,7c5.1-2.6,11.2-2.6,16.3,0l39.5,19.8c6.2,3.1,10.1,9.4,10.1,16.3v120.7C157.5,173.9,149.4,182,139.3,182z"}]
   [:circle {:cx "99.8", :cy "45.6", :r "14.2"}]
   [:line {:x1 "99.8", :x2 "99.8", :y1 "108.6", :y2 "150.7"}]
   [:line {:x1 "78.7", :x2 "120.9", :y1 "129.8", :y2 "129.8"}]])

(def add-note
  [:svg
   {:y               "0px", :x "0px",
    :fill            "none",
    :stroke-linejoin "round",
    :xmlns           "http://www.w3.org/2000/svg",
    ;:style           "enable-background:new 0 0 192 212.7;",
    :stroke-linecap  "round",
    :stroke-width    "8",
    :version         "1.1",
    :viewBox         "0 0 192 216"}
   [:path
    {:d
     "M67.9,4h92.4c10.2,0,18.5,8.3,18.5,18.5v167.7c0,10.2-8.3,18.5-18.5,18.5H31.7c-10.2,0-18.5-8.3-18.5-18.5V58.7 c0-4.9,1.9-9.6,5.4-13L54.9,9.4C58.4,6,63.1,4,67.9,4z"}]
   [:path {:d "M15.1,51.1h26.8c10.2,0,18.5-8.3,18.5-18.5V5.7"}]
   [:line {:x1 "96", :x2 "96", :y1 "76.8", :y2 "135.9"}]
   [:line {:x1 "66.5", :x2 "125.6", :y1 "106.3", :y2 "106.3"}]])

(def arrow-out-of-square
  [:svg {:viewBox "0 0 1000 1000" :xmlns "http://www.w3.org/2000/svg"}
   [:path {:d "M213.572 585.656c8.137 8.137 8.137 21.331 0 29.466s-21.331 8.137-29.466 0l-156.294-156.294c-4.075-4.075-6.106-9.401-6.106-14.734s2.033-10.659 6.106-14.734l156.294-156.294c8.137-8.137 21.331-8.137 29.466 0s8.137 21.331 0 29.466l-120.708 120.722h606.116c11.503 0 20.838 9.336 20.838 20.838s-9.336 20.838-20.838 20.838h-606.116l120.708 120.722zM271.778 329.478v-122.483c0-65.705 49.514-117.166 112.731-117.166h478.246c64.819 0 117.555 52.566 117.555 117.166v478.257c0 63.423-51.63 113.103-117.54 113.103h-478.257c-64.268 0-112.731-48.629-112.731-113.094v-126.557c0-11.503 9.336-20.838 20.838-20.838s20.838 9.336 20.838 20.838v126.557c0 42.042 29.216 71.416 71.049 71.416h478.246c43.264 0 75.875-30.707 75.875-71.416v-478.257c0-41.635-34.041-75.499-75.866-75.499h-478.257c-40.502 0-71.049 32.456-71.049 75.491v122.483c0 11.503-9.336 20.838-20.838 20.838s-20.838-9.336-20.838-20.838z"}]])

(def arrow-right-dashed
  [:svg
   {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 209.34 208.14"}
   [:polyline {:points "69.83 104.07 134.7 104.07 199.57 104.07" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "4 104.07 23.08 104.07 42.17 104.07" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "105.27 4 155.31 54.03 205.34 104.07 155.31 154.11 105.27 204.14" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def branched-tree
  ;; its ring leaves 4 to the edge, half of a line thicker than 8 is outside
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 210.8 210.8" :overflow "visible"}
   [:path {:d "M216.4,115a101.4,101.4,0,1,0-29.7,71.7A101.08,101.08,0,0,0,216.4,115Z" :transform "translate(-9.6 -9.6)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "105.4 206.8 105.4 126.92 105.4 47.04" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "55.86 111.54 80.12 135.8 104.38 160.05" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "156.73 64.9 131.06 90.56 105.4 116.23" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def close
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 198.42 198.42"}
   [:polyline {:points "4 194.42 99.21 99.2 194.42 4" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:polyline {:points "4 4 99.21 99.2 194.42 194.42" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def chevron-down
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 191.11 99.54"}
   [:polyline {:points "187.11 4 141.33 49.77 95.55 95.54 49.78 49.77 4 4"
               :fill   "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def chevron-up
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 191.12 99.56"}
   [:polyline {:points         "4 95.56 49.77 49.79 95.55 4 141.33 49.79 187.12 95.56" :fill "none"
               :stroke-linecap "round" :stroke-linejoin "round"}]])

(def chevron-right
  [:svg {:viewBox "0 0 192 192" :xmlns "http://www.w3.org/2000/svg"}
   [:polyline {:points         "50.23 4.445 96 50.225 141.77 96.005 96 141.775 50.23 187.555" :fill "none"
               :stroke-linecap "round" :stroke-linejoin "round"}]])

(def edit
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 211.35 211.35"}
   [:polygon {:points "17.1 150.25 10.55 178.8 4 207.35 32.55 200.8 61.1 194.25 129.67 125.68 198.24 57.1 176.24 35.11 154.24 13.11 85.67 81.68 17.1 150.25" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:path {:d "M163.57,22.44a31.11,31.11,0,0,1,44,44" :transform "translate(-9.33 -9.33)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "187.15 68.2 165.15 46.2 143.15 24.2" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "176.48 78.86 154.48 56.86 132.48 34.86" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "149.08 84.06 104.35 128.78 59.62 173.52" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "127.61 62.59 82.88 107.32 38.15 152.05" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "4 207.35 10.2 201.15 16.4 194.94" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:path {:d "M26.76,159.89l6.4-.67,6.4-.67a9.77,9.77,0,0,1,10.73,10.73h0A9.77,9.77,0,0,0,61,180h0a9.77,9.77,0,0,1,10.73,10.73l-.67,6.4-.67,6.4" :transform "translate(-9.33 -9.33)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def eraser
  "eraser_ATR.svg but optimized"
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 213.62 187.91"}
   [:path {:d "M65.96 73.38l32-32 32-32a18.28 18.28 0 0125.86 0l24.19 24.19 24.19 24.19a18.28 18.28 0 010 25.86l-32 32-32 32-37.13-37.13z"}]
   [:path {:fill "none" :stroke-miterlimit "10" :stroke-width "8" :d "M65.96 73.38l37.13 37.14 37.12 37.13"}]
   [:path {:d "M16.72 182.47a5.43 5.43 0 10-1.59 3.85 5.46 5.46 0 001.59-3.85z"}]
   [:path {:d "M97.81 182.47H43.53a18.28 18.28 0 01-12.93-5.35L19.98 166.5 9.36 155.88a18.28 18.28 0 010-25.86l60.33-60.33 60.33-60.33a18.28 18.28 0 0125.86 0l24.19 24.19 24.19 24.19a18.28 18.28 0 010 25.86l-46.76 46.76-46.76 46.76a18.28 18.28 0 01-12.93 5.35z" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def expand
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 214 214"}
   [:path {:d "M80 80L34 34M62 34H34V62M134 80L180 34M152 34H180V62M134 134L180 180M152 180H180V152M80 134L34 180M62 180H34V152"
           :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def eye-symbol
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 197.14 113.47"}
   [:path {:d "M115,62.26a110.58,110.58,0,0,0-54.92,14.5A111.74,111.74,0,0,0,20.43,115a111.72,111.72,0,0,0,39.65,38.23,111.26,111.26,0,0,0,109.84,0A111.8,111.8,0,0,0,209.57,115,111.13,111.13,0,0,0,115,62.26Z" :transform "translate(-16.43 -58.26)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:path {:d "M157,115A42,42,0,1,1,144.7,85.3,41.87,41.87,0,0,1,157,115Z" :transform "translate(-16.43 -58.26)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]
   [:path {:d "M115,142.24A27.25,27.25,0,0,1,87.75,115" :transform "translate(-16.43 -58.26)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round"}]])

(def fullscreen
  [:svg {:viewBox "0 0 1000 1000" :xmlns "http://www.w3.org/2000/svg"}
   [:path {:d "M265.073 971.207c0-12.978-10.522-23.5-23.5-23.5H65.323c-6.489 0-11.75-5.261-11.75-11.75v-176.25c0-12.978-10.522-23.5-23.5-23.5s-23.5 10.522-23.5 23.5v211.5c0 12.978 10.522 23.5 23.5 23.5h211.5c12.978 0 23.5-10.522 23.5-23.5zm705-235c-12.978 0-23.5 10.522-23.5 23.5v176.25c0 6.489-5.261 11.75-11.75 11.75h-176.25c-12.978 0-23.5 10.522-23.5 23.5s10.522 23.5 23.5 23.5h211.5c12.978 0 23.5-10.522 23.5-23.5v-211.5c0-12.978-10.522-23.5-23.5-23.5zm-940-470c12.978 0 23.5-10.522 23.5-23.5V66.457c0-6.489 5.261-11.75 11.75-11.75h176.25c12.978 0 23.5-10.522 23.5-23.5s-10.522-23.5-23.5-23.5h-211.5c-12.978 0-23.5 10.522-23.5 23.5v211.5c0 12.978 10.522 23.5 23.5 23.5zm705-235c0 12.978 10.522 23.5 23.5 23.5h176.25c6.489 0 11.75 5.261 11.75 11.75v176.25c0 12.978 10.522 23.5 23.5 23.5s23.5-10.522 23.5-23.5v-211.5c0-12.978-10.522-23.5-23.5-23.5h-211.5c-12.978 0-23.5 10.522-23.5 23.5z"}]])

(def gear-wheel
  [:svg
   {:viewBox "0 0 1000 1000" :xmlns "http://www.w3.org/2000/svg"}
   [:path {:d "M500 588.572c-48.839 0-88.572-39.733-88.572-88.572 0-48.839 39.733-88.572 88.572-88.572 48.839 0 88.572 39.733 88.572 88.572 0 48.839-39.733 88.572-88.572 88.572zm0-141.715c-29.3 0-53.143 23.844-53.143 53.143s23.844 53.143 53.143 53.143 53.143-23.844 53.143-53.143-23.844-53.143-53.143-53.143zm478.285 70.858H924.7c-4.287 103.876-45.968 198.24-111.989 269.948l38.015 38.015c6.927 6.927 6.927 18.121 0 25.048s-18.121 6.927-25.048 0l-38.015-38.015C715.955 878.715 621.591 920.414 517.715 924.7v53.585c0 9.796-7.919 17.715-17.715 17.715s-17.715-7.919-17.715-17.715V924.7c-103.876-4.287-198.24-45.968-269.948-111.989l-38.015 38.015c-6.927 6.927-18.121 6.927-25.048 0s-6.927-18.121 0-25.048l38.015-38.015C121.285 715.955 79.586 621.591 75.3 517.715H21.715C11.919 517.715 4 509.796 4 500s7.919-17.715 17.715-17.715H75.3c4.287-103.876 45.968-198.24 111.989-269.948l-38.015-38.015c-6.927-6.927-6.927-18.121 0-25.048a17.664 17.664 0 0112.524-5.191c4.535 0 9.069 1.736 12.524 5.191l38.015 38.015C284.045 121.285 378.409 79.586 482.285 75.3V21.715C482.285 11.919 490.204 4 500 4s17.715 7.919 17.715 17.715V75.3c103.876 4.287 198.24 45.968 269.948 111.989l38.015-38.015a17.664 17.664 0 0112.524-5.191c4.535 0 9.069 1.736 12.524 5.191 6.927 6.927 6.927 18.121 0 25.048l-38.015 38.015c66.004 71.708 107.703 166.072 111.989 269.948h53.585c9.796 0 17.715 7.919 17.715 17.715s-7.919 17.715-17.715 17.715zM500 110.285c-214.892 0-389.715 174.823-389.715 389.715 0 214.892 174.823 389.715 389.715 389.715 214.892 0 389.715-174.823 389.715-389.715 0-214.892-174.823-389.715-389.715-389.715z"}]])

(def lock
  "Padlock — rectangular body, arched shackle (replaces the old round-body lock)."
  [:svg {:xmlns           "http://www.w3.org/2000/svg"
         :viewBox         "0 0 24 24"
         :fill            "none"
         :stroke          "currentColor"
         :stroke-width    1.7
         :stroke-linecap  "round"
         :stroke-linejoin "round"}
   [:rect {:x 5 :y 11 :width 14 :height 10.5 :rx 2}]
   [:path {:d "M8 11V7.8a4 4 0 0 1 8 0V11"}]])

(def magnifying-glass
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 207.64 207.64"}
   [:path {:d "M173.05,94.13A78.92,78.92,0,1,0,149.94,150,78.72,78.72,0,0,0,173.05,94.13Z" :transform "translate(-11.18 -11.19)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "138.75 138.76 171.2 171.2 203.64 203.64" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def note
  [:svg
   {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 161.86 157"}
   [:path {:d "M148.57,94.12v61.59A18.29,18.29,0,0,1,130.28,174H40.86a18.29,18.29,0,0,1-18.29-18.29V43.29A18.29,18.29,0,0,1,40.86,25h89.42a18.29,18.29,0,0,1,18.29,18.29V67.88" :transform "translate(-18.57 -21)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "30" :y1 "33" :x2 "104" :y2 "33" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "30" :y1 "63" :x2 "85" :y2 "63" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "30" :y1 "93" :x2 "55" :y2 "93" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "30" :y1 "123" :x2 "52" :y2 "123" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:path {:d "M173.71,69l-75,75H85.57V130.88l75-75a9.28,9.28,0,0,1,13.12,0h0A9.28,9.28,0,0,1,173.71,69Z" :transform "translate(-18.57 -21)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "133.75" :y1 "43.13" :x2 "146.87" :y2 "56.25" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def sign-out-2
  [:svg {:viewBox "0 0 1000 1000" :xmlns "http://www.w3.org/2000/svg"}
   [:path {:d "M997.51 433.049l17.231 17.396-204.522 200.868-34.168-34.789 187.053-183.711-0.238 34.553-184.931-186.695 34.643-34.316 184.931 186.695zM936.728 428.358h24.381v48.762h-537.663v-48.762h513.282zM649.373 791.105c-14.948 9.716-31.79 19.406-50.222 28.451-53.105 26.063-108.65 41.776-164.3 41.776-93.243-0.001-194.412-35.010-271.37-98.554-90.76-74.941-142.808-183.391-142.808-318.204 0-239.146 186.467-415.030 414.178-415.030 58.372 0 114.559 15.236 166.655 40.546 18.156 8.821 34.542 18.279 48.925 27.772 8.781 5.795 15.059 10.411 18.593 13.253l-30.556 38.001c-0.472-0.379-1.642-1.281-3.479-2.631-3.216-2.365-7.034-5.031-11.418-7.925-12.674-8.365-27.225-16.764-43.374-24.609-45.919-22.309-95.095-35.644-145.347-35.644-201.396 0-365.416 154.71-365.416 366.268 0 120.134 45.454 214.845 125.093 280.603 68.056 56.194 158.212 87.392 240.323 87.393 47.273 0 95.869-13.748 142.816-36.788 16.586-8.14 31.75-16.864 45.131-25.562 4.642-3.017 8.713-5.802 12.169-8.278 1.991-1.427 3.284-2.392 3.835-2.819l29.889 38.527c-3.68 2.855-10.225 7.544-19.319 13.454z"}]])

(defn star
  [{::keys [contour-color fill-color no-color? css-paint?]
    :or    {contour-color :black fill-color :none}}]
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 199.53 190.15"}
   [:polygon (cond-> {:points          "99.76 4 126.55 67.83 195.53 73.58 143.1 118.78 158.95 186.16 99.76 150.26 40.58 186.16 56.42 118.78 4 73.58 72.98 67.83 99.76 4"
                      :stroke-linecap  "round"
                      :stroke-linejoin "round"}
                     (not css-paint?) (assoc :fill fill-color :stroke-width "8")
                     (and (not css-paint?) (not no-color?)) (assoc :stroke contour-color))]])

(def reload
  "for reloading the app: one clockwise turn"
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 24 24"}
   [:path {:d "M20.5 15A9 9 0 1 1 18.4 5.6L22 9" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "1.6"}]
   [:polyline {:points "22 3.5 22 9 16.5 9" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "1.6"}]])

(def reset
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 203.34 203.34"}
   [:path {:d "M212.67,115a97.68,97.68,0,1,0-28.61,69.06A97.33,97.33,0,0,0,212.67,115Z" :transform "translate(-13.33 -13.33)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polyline {:points "32.59 32.59 101.67 101.67 170.72 170.72" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def repeat-bolder
  "for recurring tasks, like music repeat"
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "-20 -25 200.2 200.2"}
   [:path {:d "M38.9,145.62V81.68A18.3,18.3,0,0,1,57.19,63.39H158.45" :transform "translate(-34.9 -39.27)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polygon {:points "145.33 24.13 127.89 14.07 110.46 4 110.46 24.13 110.46 44.26 127.89 34.2 145.33 24.13" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:path {:d "M191.1,84.38v63.94a18.3,18.3,0,0,1-18.29,18.29H71.54" :transform "translate(-34.9 -39.27)" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:polygon {:points "14.88 127.33 32.31 137.4 49.75 147.46 49.75 127.33 49.75 107.21 32.31 117.27 14.88 127.33" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def world
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "-27 -27.5 269.8 269.8"}
   [:circle {:cx "106.4" :cy "106.4" :r "102.4" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "106.39" :y1 "208.58" :x2 "106.39" :y2 "4.06" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "8.98" :y1 "137.54" :x2 "203.96" :y2 "137.54" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:line {:x1 "9.23" :y1 "74.99" :x2 "203.95" :y2 "74.99" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]
   [:ellipse {:cx "106.4" :cy "106.4" :rx "50.22" :ry "102.4" :fill "none" :stroke-linecap "round" :stroke-linejoin "round" :stroke-width "8"}]])

(def task-checkmark
  [:svg {:xmlns "http://www.w3.org/2000/svg" :viewBox "0 0 198.1 134.55"}
   [:polyline {:points "4 67 35.77 98.77 67.55 130.55 130.82 67.27 194.1 4"
               :fill "none"
               :stroke-linecap "round" :stroke-linejoin "round"}]])

(def calendar
  [:svg {:viewBox "0 0 100 100" :fill "currentColor" :fill-rule "evenodd"}
   [:path {:d "M 9.501 95.433 L 90.477 95.433 C 94.616 95.433 97.989 92.065 97.989 87.921 L 97.989 12.948 C 97.989 8.805 94.616 5.433 90.474 5.433 L 9.504 5.433 C 5.361 5.433 1.989 8.805 1.989 12.948 L 1.989 87.921 C 1.989 92.065 5.359 95.433 9.501 95.433 Z M 90.474 11.433 C 91.309 11.433 91.989 12.114 91.989 12.948 L 91.989 87.921 C 91.989 88.755 91.312 89.433 90.477 89.433 L 9.501 89.433 C 8.666 89.433 7.989 88.755 7.989 87.921 L 7.989 12.948 C 7.989 12.114 8.669 11.433 9.504 11.433 L 90.474 11.433 Z M 4.989 29.433 L 94.989 29.433 C 96.645 29.433 97.989 28.089 97.989 26.433 C 97.989 24.777 96.645 23.433 94.989 23.433 L 4.989 23.433 C 3.33 23.433 1.989 24.777 1.989 26.433 C 1.989 28.089 3.33 29.433 4.989 29.433 Z M 76.989 53.433 C 76.989 55.09 78.332 56.433 79.989 56.433 C 81.646 56.433 82.989 55.09 82.989 53.433 C 82.989 51.776 81.646 50.433 79.989 50.433 C 78.332 50.433 76.989 51.776 76.989 53.433 Z M 76.989 65.433 C 76.989 67.09 78.332 68.433 79.989 68.433 C 81.646 68.433 82.989 67.09 82.989 65.433 C 82.989 63.776 81.646 62.433 79.989 62.433 C 78.332 62.433 76.989 63.776 76.989 65.433 Z M 76.989 77.433 C 76.989 79.09 78.332 80.433 79.989 80.433 C 81.646 80.433 82.989 79.09 82.989 77.433 C 82.989 75.776 81.646 74.433 79.989 74.433 C 78.332 74.433 76.989 75.776 76.989 77.433 Z M 28.989 41.433 C 28.989 43.09 30.332 44.433 31.989 44.433 C 33.646 44.433 34.989 43.09 34.989 41.433 C 34.989 39.776 33.646 38.433 31.989 38.433 C 30.332 38.433 28.989 39.776 28.989 41.433 Z M 28.989 53.433 C 28.989 55.09 30.332 56.433 31.989 56.433 C 33.646 56.433 34.989 55.09 34.989 53.433 C 34.989 51.776 33.646 50.433 31.989 50.433 C 30.332 50.433 28.989 51.776 28.989 53.433 Z M 28.989 65.433 C 28.989 67.09 30.332 68.433 31.989 68.433 C 33.646 68.433 34.989 67.09 34.989 65.433 C 34.989 63.776 33.646 62.433 31.989 62.433 C 30.332 62.433 28.989 63.776 28.989 65.433 Z M 28.989 77.433 C 28.989 79.09 30.332 80.433 31.989 80.433 C 33.646 80.433 34.989 79.09 34.989 77.433 C 34.989 75.776 33.646 74.433 31.989 74.433 C 30.332 74.433 28.989 75.776 28.989 77.433 Z M 16.989 41.433 C 16.989 43.09 18.332 44.433 19.989 44.433 C 21.646 44.433 22.989 43.09 22.989 41.433 C 22.989 39.776 21.646 38.433 19.989 38.433 C 18.332 38.433 16.989 39.776 16.989 41.433 Z M 16.989 53.433 C 16.989 55.09 18.332 56.433 19.989 56.433 C 21.646 56.433 22.989 55.09 22.989 53.433 C 22.989 51.776 21.646 50.433 19.989 50.433 C 18.332 50.433 16.989 51.776 16.989 53.433 Z M 16.989 65.433 C 16.989 67.09 18.332 68.433 19.989 68.433 C 21.646 68.433 22.989 67.09 22.989 65.433 C 22.989 63.776 21.646 62.433 19.989 62.433 C 18.332 62.433 16.989 63.776 16.989 65.433 Z M 52.989 41.433 C 52.989 43.09 54.332 44.433 55.989 44.433 C 57.646 44.433 58.989 43.09 58.989 41.433 C 58.989 39.776 57.646 38.433 55.989 38.433 C 54.332 38.433 52.989 39.776 52.989 41.433 Z M 52.989 53.433 C 52.989 55.09 54.332 56.433 55.989 56.433 C 57.646 56.433 58.989 55.09 58.989 53.433 C 58.989 51.776 57.646 50.433 55.989 50.433 C 54.332 50.433 52.989 51.776 52.989 53.433 Z M 52.989 65.433 C 52.989 67.09 54.332 68.433 55.989 68.433 C 57.646 68.433 58.989 67.09 58.989 65.433 C 58.989 63.776 57.646 62.433 55.989 62.433 C 54.332 62.433 52.989 63.776 52.989 65.433 Z M 52.989 77.433 C 52.989 79.09 54.332 80.433 55.989 80.433 C 57.646 80.433 58.989 79.09 58.989 77.433 C 58.989 75.776 57.646 74.433 55.989 74.433 C 54.332 74.433 52.989 75.776 52.989 77.433 Z M 64.989 41.433 C 64.989 43.09 66.332 44.433 67.989 44.433 C 69.646 44.433 70.989 43.09 70.989 41.433 C 70.989 39.776 69.646 38.433 67.989 38.433 C 66.332 38.433 64.989 39.776 64.989 41.433 Z M 64.989 53.433 C 64.989 55.09 66.332 56.433 67.989 56.433 C 69.646 56.433 70.989 55.09 70.989 53.433 C 70.989 51.776 69.646 50.433 67.989 50.433 C 66.332 50.433 64.989 51.776 64.989 53.433 Z M 64.989 65.433 C 64.989 67.09 66.332 68.433 67.989 68.433 C 69.646 68.433 70.989 67.09 70.989 65.433 C 70.989 63.776 69.646 62.433 67.989 62.433 C 66.332 62.433 64.989 63.776 64.989 65.433 Z M 64.989 77.433 C 64.989 79.09 66.332 80.433 67.989 80.433 C 69.646 80.433 70.989 79.09 70.989 77.433 C 70.989 75.776 69.646 74.433 67.989 74.433 C 66.332 74.433 64.989 75.776 64.989 77.433 Z M 40.989 41.433 C 40.989 43.09 42.332 44.433 43.989 44.433 C 45.646 44.433 46.989 43.09 46.989 41.433 C 46.989 39.776 45.646 38.433 43.989 38.433 C 42.332 38.433 40.989 39.776 40.989 41.433 Z M 40.989 53.433 C 40.989 55.09 42.332 56.433 43.989 56.433 C 45.646 56.433 46.989 55.09 46.989 53.433 C 46.989 51.776 45.646 50.433 43.989 50.433 C 42.332 50.433 40.989 51.776 40.989 53.433 Z M 40.989 65.433 C 40.989 67.09 42.332 68.433 43.989 68.433 C 45.646 68.433 46.989 67.09 46.989 65.433 C 46.989 63.776 45.646 62.433 43.989 62.433 C 42.332 62.433 40.989 63.776 40.989 65.433 Z M 40.989 77.433 C 40.989 79.09 42.332 80.433 43.989 80.433 C 45.646 80.433 46.989 79.09 46.989 77.433 C 46.989 75.776 45.646 74.433 43.989 74.433 C 42.332 74.433 40.989 75.776 40.989 77.433 Z"}]])

(def triangle-down-filled
  [:svg {:unicode "&#xe903;" :glyph-name "filled-triangle-down" :viewBox "0 0 1000 1000" :xmlns "http://www.w3.org/2000/svg"}
   [:path {:horiz-adv-x "1027" :d "M146.775 723.105c-92.031 0-119.133-92.675-67.045-144.627l372.633-378.936c34.328-34.328 90.007-36.122 124.242-1.702l372.725 375.209c46.752 46.844 26.137 150.057-65.94 150.057-96.815 0-663.082 0-736.614 0z"}]])


;;;; Drawn with a line, on a grid of 24 ;;;;

(defn- s24 [& body]
  (into [:svg {:xmlns           "http://www.w3.org/2000/svg"
               :viewBox         "0 0 24 24"
               :fill            "none"
               :stroke          "currentColor"
               :stroke-width    1.7
               :stroke-linecap  "round"
               :stroke-linejoin "round"}]
        body))

(def person
  "Head + shoulders."
  (s24
    [:circle {:cx 12 :cy 8 :r 3.4}]
    [:path {:d "M5.4 19.2c1.3-3.5 3.8-5.1 6.6-5.1s5.3 1.6 6.6 5.1"}]))

(def gear
  "Settings — hex nut + hub (reads clean at 18px)."
  (s24
    [:path {:d "M12 3.5 18.5 7.2v9.6L12 20.5 5.5 16.8V7.2Z"}]
    [:circle {:cx 12 :cy 12 :r 3.1}]))

(def globe
  "Integrations / world."
  (s24
    [:circle {:cx 12 :cy 12 :r 8.2}]
    [:path {:d "M3.8 12h16.4"}]
    [:path {:d "M12 3.8c2.5 2.7 3.7 5.5 3.7 8.2s-1.2 5.5-3.7 8.2c-2.5-2.7-3.7-5.5-3.7-8.2s1.2-5.5 3.7-8.2Z"}]))

(def apps
  "App management — 2×2 tile grid."
  (s24
    [:rect {:x 4 :y 4 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 13.6 :y 4 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 4 :y 13.6 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 13.6 :y 13.6 :width 6.4 :height 6.4 :rx 1.2}]))

(def card
  "Payment card."
  (s24
    [:rect {:x 3.4 :y 6.2 :width 17.2 :height 11.6 :rx 1.8}]
    [:path {:d "M3.4 10.2h17.2"}]
    [:path {:d "M7.2 14.8h4.2"}]))

(def database
  "Data cylinder."
  (s24
    [:ellipse {:cx 12 :cy 6.4 :rx 7.2 :ry 2.6}]
    [:path {:d "M4.8 6.4v11.2c0 1.4 3.2 2.6 7.2 2.6s7.2-1.2 7.2-2.6V6.4"}]
    [:path {:d "M4.8 12c0 1.4 3.2 2.6 7.2 2.6s7.2-1.2 7.2-2.6"}]))

(def badge
  "Medal / plan badge."
  (s24
    [:circle {:cx 12 :cy 9.2 :r 5.4}]
    [:path {:d "M9.2 13.8 8 20.2 12 17.8 16 20.2 14.8 13.8"}]))

(def archive-box
  "Archive / export box."
  (s24
    [:path {:d "M4.2 8.2h15.6v10.6a1.6 1.6 0 0 1-1.6 1.6H5.8a1.6 1.6 0 0 1-1.6-1.6Z"}]
    [:path {:d "M3.4 4.6h17.2v3.6H3.4Z"}]
    [:path {:d "M10 12.4h4"}]))

(def coin
  "Plan coin."
  (s24
    [:circle {:cx 12 :cy 12 :r 8.2}]
    [:circle {:cx 12 :cy 12 :r 5.2}]
    [:path {:d "M12 8.4v7.2"}]
    [:path {:d "M10.2 10.2c.6-.8 1.4-1.1 2.2-1.1 1.3 0 2.2.7 2.2 1.8s-.9 1.7-2.2 1.7c-1.2 0-2.1.6-2.2 1.7.1 1 .9 1.7 2.2 1.7.9 0 1.7-.4 2.2-1.1"}]))

(def receipt
  "Billing receipt."
  (s24
    [:path {:d "M7 3.8h10a1.4 1.4 0 0 1 1.4 1.4v14.2l-2.1-1.3-2.1 1.3-2.2-1.3-2.1 1.3-2.1-1.3-2.2 1.3V5.2A1.4 1.4 0 0 1 7 3.8Z"}]
    [:path {:d "M9.2 8.4h5.6M9.2 11.4h5.6M9.2 14.4h3.4"}]))

(def shield
  "Heater with a check mark."
  (s24
    [:path {:d "M12 3.2 19.2 6.4v6.2c0 4.2-2.9 7.1-7.2 8.4-4.3-1.3-7.2-4.2-7.2-8.4V6.4Z"}]
    [:path {:d "M8.6 12.2 11 14.6 15.6 9.4"}]))

(def external
  "Open-in-new: square + arrow out."
  (s24
    [:path {:d "M14 4.6h5.4V10"}]
    [:path {:d "M10.2 13.8 19.4 4.6"}]
    [:path {:d "M17.8 14.2v4.4a1.4 1.4 0 0 1-1.4 1.4H5.4A1.4 1.4 0 0 1 4 18.6V7.6A1.4 1.4 0 0 1 5.4 6.2h4.4"}]))

(def timeline
  "Timeflow — exact 5-rounded-square zoom stream from mobile tabs (`svgs/timeline`),
   framed tightly for 24–28px nav icons."
  [:svg {:xmlns           "http://www.w3.org/2000/svg"
         :viewBox         "20 20 522 522"
         :fill            "none"
         :stroke          "currentColor"
         :stroke-width    33
         :stroke-linecap  "round"
         :stroke-linejoin "round"}
   [:path {:d "M501.8,118.9H462c-10.1,0-18.3-8.2-18.3-18.3V60.8c0-10.1,8.2-18.3,18.3-18.3h39.8c10.1,0,18.3,8.2,18.3,18.3v39.8C520.1,110.7,511.9,118.9,501.8,118.9z"}]
   [:path {:d "M100.6,520.1H60.8c-10.1,0-18.3-8.2-18.3-18.3V462c0-10.1,8.2-18.3,18.3-18.3h39.8c10.1,0,18.3,8.2,18.3,18.3v39.8C118.9,511.9,110.7,520.1,100.6,520.1z"}]
   [:path {:d "M443.8,221.2h-84.1c-10.1,0-18.3-8.2-18.3-18.3v-84.1c0-10.1,8.2-18.3,18.3-18.3h84.1c10.1,0,18.3,8.2,18.3,18.3v84.1C462,213,453.9,221.2,443.8,221.2z"}]
   [:path {:d "M202.9,462h-84.1c-10.1,0-18.3-8.2-18.3-18.3v-84.1c0-10.1,8.2-18.3,18.3-18.3h84.1c10.1,0,18.3,8.2,18.3,18.3v84.1C221.2,453.9,213,462,202.9,462z"}]
   [:path {:d "M349.5,367.8H213.1c-10.1,0-18.3-8.2-18.3-18.3V213.1c0-10.1,8.2-18.3,18.3-18.3h136.4c10.1,0,18.3,8.2,18.3,18.3v136.4C367.8,359.6,359.6,367.8,349.5,367.8z"}]])

(def sign-out
  "Door frame + arrow leaving."
  (s24
    [:path {:d "M10.2 4.6H6.8A1.4 1.4 0 0 0 5.4 6v12a1.4 1.4 0 0 0 1.4 1.4h3.4"}]
    [:path {:d "M13.2 12h7.2"}]
    [:path {:d "M17.2 8.2 21 12l-3.8 3.8"}]))

(def filter-reset
  "A funnel with an x: the filter is taken off"
  (s24
    [:path {:d "M3 4.5h16l-6.2 7.3v3.4M3 4.5l6.2 7.3v7.7l2.4-1.3"}]
    [:path {:d "M15.5 15.5l5 5M20.5 15.5l-5 5"}]))

(def nav-collapse
  "Collapse left rail."
  (s24
    [:path {:d "M5.4 5.4v13.2"}]
    [:path {:d "M18.6 12H10.2"}]
    [:path {:d "M13.8 8.4 10.2 12l3.6 3.6"}]))

(def nav-expand
  "Expand left rail."
  (s24
    [:path {:d "M5.4 5.4v13.2"}]
    [:path {:d "M9.4 12h8.4"}]
    [:path {:d "M14.2 8.4 17.8 12l-3.6 3.6"}]))

(def tag-plus
  "New tag."
  (s24
    [:path {:d "M6.2 8.4 12 4l5.8 4.4v9.8a2 2 0 0 1-2 2H8.2a2 2 0 0 1-2-2Z"}]
    [:path {:d "M12 10.8v6M9 13.8h6"}]))

(def unfold
  "Open all: the two halves go apart."
  (s24
    [:path {:d "M7.6 8.8 12 4.4l4.4 4.4M7.6 15.2l4.4 4.4 4.4-4.4"}]))

(def fold
  "Close all: the two halves come together."
  (s24
    [:path {:d "M7.6 4.8 12 9.2l4.4-4.4M7.6 19.2l4.4-4.4 4.4 4.4"}]))

(def zoom-in
  (s24
    [:circle {:cx 10.8 :cy 10.8 :r 6.6}]
    [:path {:d "M15.6 15.6 20 20M10.8 8.2v5.2M8.2 10.8h5.2"}]))

(def zoom-out
  (s24
    [:circle {:cx 10.8 :cy 10.8 :r 6.6}]
    [:path {:d "M15.6 15.6 20 20M8.2 10.8h5.2"}]))

(def centre
  "Back to the middle: the corners of the frame and what is in it."
  (s24
    [:path {:d "M4.6 8.6v-2a2 2 0 0 1 2-2h2M15.4 4.6h2a2 2 0 0 1 2 2v2M19.4 15.4v2a2 2 0 0 1-2 2h-2M8.6 19.4h-2a2 2 0 0 1-2-2v-2"}]
    [:circle {:cx 12 :cy 12 :r 2.6}]))


;;;; By name ;;;;

(def icons--line
  "Strokes only: nothing may fill their insides"
  {:icons/external             external
   :icons/timeline             timeline
   :icons/sign-out             sign-out
   :icons/person               person
   :icons/gear                 gear
   :icons/globe                globe
   :icons/apps                 apps
   :icons/card                 card
   :icons/database             database
   :icons/archive-box          archive-box
   :icons/shield               shield
   :icons/receipt              receipt
   :icons/coin                 coin
   :icons/badge                badge
   :icons/filter-reset         filter-reset
   :icons/unfold               unfold
   :icons/fold                 fold
   :icons/zoom-in              zoom-in
   :icons/zoom-out             zoom-out
   :icons/centre               centre
   :icons/tag-plus             tag-plus
   :icons/nav-collapse         nav-collapse
   :icons/nav-expand           nav-expand})

(def icons
  (merge
    {:icons/add                  add
    :icons/add-tag              add-tag
    :icons/add-note             add-note
    :icons/share                arrow-out-of-square
    :icons/arrow-down-dashed    arrow-right-dashed
    :icons/arrow-right-dashed   arrow-right-dashed
    :icons/arrow-left-dashed    arrow-right-dashed
    :icons/branches             branched-tree
    :icons/calendar             calendar
    :icons/chevron-down         chevron-down
    :icons/chevron-up           chevron-up
    :icons/chevron-left         chevron-right
    :icons/chevron-right        chevron-right
    :icons/task-checkmark       task-checkmark
    :icons/triangle-down-filled triangle-down-filled
    :icons/close                close
    :icons/edit                 edit
    :icons/visibility           eye-symbol
    :icons/expand               expand
    :icons/eraser               eraser
    :icons/fullscreen           fullscreen
    :icons/lock                 lock
    :icons/note                 note
    :icons/reload               reload
    :icons/repeat               repeat-bolder
    :icons/reset                reset
    :icons/search               magnifying-glass
    :icons/sign-out-2           sign-out-2
    :icons/settings             gear-wheel
    :icons/star-blank           (star {::no-color? true})
    :icons/star-filled          (star {::css-paint? true})
    :icons/world                world}
    icons--line))

(def outline-icon-ids
  (into #{:icons/add-tag :icons/add-note :icons/lock}
        (keys icons--line)))


;;;; Drawing ;;;;

(def ^:private svg-shape-tags
  #{:svg :path :circle :line :polyline :polygon :ellipse :rect :g})

(defn normalize-icon-svg
  "Keep outline glyphs as fill:none. Does not change stroke-width."
  [outline? svg]
  (if-not outline?
    svg
    (walk/postwalk
      (fn [x]
        (if-not (and (vector? x)
                     (keyword? (first x))
                     (svg-shape-tags (first x)))
          x
          (let [tag (first x)
                has-attrs? (map? (second x))
                attrs (if has-attrs? (second x) {})
                attrs' (cond-> attrs
                         true (assoc :fill "none")
                         (= :svg tag) (assoc :stroke "currentColor"))]
            (if has-attrs?
              (assoc x 1 attrs')
              (into [tag attrs'] (rest x))))))
      svg)))

(defn vec-w-attrs
  [[n-name ?props & children :as v] params]
  (if (map? ?props)
    (into [n-name (merge ?props params)] children)
    (into [n-name params] (cons ?props children))))

(defn force-params [icon params]
  (walk/postwalk
    (fn [x]
      (cond-> x
        (and (vector? x) (#{:svg :path} (first x)))
        (vec-w-attrs params)))
    icon))

(defn dissoc-stroke-width [icon]
  (walk/postwalk
    (fn [x] (cond-> x (map? x) (dissoc :stroke-width)))
    icon))

(defn- ->size-style [size]
  (when size
    #?(:cljs {:width size :height size}
       :clj  (let [size (if (number? size) (str size "px") (name size))]
               (str "width: " size "; height: " size)))))

(defn- outline? [icon-name opts]
  (:icon/outline? opts (contains? outline-icon-ids icon-name)))

(defn- resolve-icon [icon-name]
  (if (vector? icon-name)
    icon-name
    (get icons icon-name)))

(defn icon
  "The first is the name of an icon or the icon itself, as hiccup; then :icon/name gives the class,
   and :icon/outline? says that nothing may fill its insides"
  ([icon-name-or-v] (icon icon-name-or-v {}))
  ([icon-name-or-v
    {:icon/keys [size colorscheme? svg-params title mods inline?]
     :keys      [active? danger? :icon/no-stroke-width?] :as opts}]
   (let [icon      (resolve-icon icon-name-or-v)
         icon-name (if (keyword? icon-name-or-v)
                     icon-name-or-v
                     (:icon/name opts))
         active?   (or active? (:icon/active? opts))
         danger?   (or danger? (:icon/danger? opts))
         mods2     (-> (dissoc opts :icon/name :icon/size :icon/svg-params :icon/mods :active? :danger? :icon/inline?
                               :icon/css-class :icon/title :icon/colorscheme? :icon/outline?))
         css-class (bem/join (bem/bem-str :svg-icon icon-name mods mods2
                                          {:outline (outline? icon-name opts)})
                             (if colorscheme? "g-colorscheme-control-icon")
                             (if inline? "g-display-ib")
                             (if active? "g-active")
                             (if danger? "g-danger"))]
     [:div {:style (->size-style size)
            :title title
            :class css-class}
      (cond-> (normalize-icon-svg (outline? icon-name opts) icon)
        svg-params (force-params (assoc svg-params :title title))
        no-stroke-width? (dissoc-stroke-width))])))

(defn icon2
  "The same with everything in one map; :icon/svg is an icon of your own, under the :icon/name"
  [{icon-name :icon/name
    :icon/keys
    [size title
     mods      ; vector or a map of bem modifiers
     colorscheme? active? danger? on-click]
    :keys     [:icon/no-stroke-width?
               :icon/viewbox
               :icon/svg-params]
    :as       opts}]
  (let [css-class (bem/join
                    (bem/bem-str :svg-icon icon-name {::active active?, ::danger danger?} mods
                                 {:outline (outline? icon-name opts)})
                    (if colorscheme? :g-colorscheme-control-icon)
                    (if danger? :g-danger)
                    (if active? :g-active))
        icon-base (or (:icon/svg opts) (resolve-icon icon-name))]

    [:div {:style    (->size-style size)
           :on-click on-click
           :title    title
           :class    css-class}
     (cond-> (normalize-icon-svg (outline? icon-name opts) icon-base)
       svg-params (force-params svg-params)
       viewbox (assoc-in [1 :viewBox] viewbox)
       no-stroke-width? (dissoc-stroke-width))]))
