# Changelog

<!--
Telegram: end each version's section with a hidden block for the StillCraft chat. Start it with a
line "<!-- tg", then 2-4 short lines in Russian for users (what is new, what is fixed), no markdown,
then close it like any HTML comment. The release notes carry it, and the chat bot posts those lines.
-->

## [1.6.2] - 2026-12-18

### Fixed
- **The last minute of an outing (#19):** it said «back at 00:07, in 1 min» when the clock already showed 00:07. In the last minute it now says «back any moment – in less than a minute»; before that the minutes are counted up honestly. The same for a trip into the Net.

<!-- tg
В последнюю минуту вылазки Шуршик больше не обещает «через 1 мин» – пишется «вернётся вот-вот, меньше чем через минуту».
-->

## [1.6.1] - 2026-12-12

### Fixed
- **Finds that vanished from the pantry (#18):** a dish, a thing made, the week's request or the widget's «Feed» could take a find with no trace. Now a find's card says where the last one went and when («into «Sweet tea»», «to Rustle's tummy», «to the week's request»), the workshop and the kitchen say under the price which finds the button will take, and of equally plain finds the tastiest is kept back for feeding.

<!-- tg
Находки больше не пропадают без следа: в карточке видно, куда ушла последняя – на какое блюдо, поделку или перекус
На кухне и в мастерской под ценой написано, что именно уйдёт
Вкусное (например, сахарная вата) тратится последним и остаётся на прокорм
-->

## [1.6.0] - 2026-12-08

### Changed
- **Good morning is yours to say (#11):** the morning's first unlock still wakes him, but he waits to be greeted: the home reads «Woke at 7:12 and waits for you to say good morning» with the Good morning button, and only then tells how the night went and hands over what he brought from his dreams. The notification asks the same. A morning greeted this way counts for the Early bird; a night not greeted by two in the afternoon is told on its own.
- **A place known by heart (#17):** once every find of a place is found, it reads «all found ✓ · +1 find» – he knows every corner there and brings one find more from an outing of 25 minutes or longer.

### Fixed
- «About 1 finds» on the outing screen reads right in Russian.

<!-- tg
Шуршик больше не рассказывает про ночь сам: утром он ждёт, когда ты пожелаешь ему доброго утра
Место, где найдено всё, теперь даёт +1 находку с каждой вылазки от 25 минут – он знает там каждый угол
-->

## [1.5.0] - 2026-11-29

### Added
- **The lamp by hand (#13):** a tap on the lamp in the nook switches it on or off; after six hours it goes back to lighting itself with the dark and the evening.

### Fixed
- **The fluff (#16):** "Cuddly" no longer grows dark spikes round him and a brown patch by the cheek; the fluff is a soft, rounder outline below the face, on a light background too.
- **Pale hints (#15):** a phone's own dark mode for apps no longer greys the paper cards and lightens their ink; hints, bubbles and plates stay readable.
- **The Net (#14):** its plate is always there now and says why he can't go – no Wi-Fi, or been today – instead of vanishing.

<!-- tg
Лампу в домике можно включать и выключать нажатием
Шуршик-неженка теперь просто пушистый, без тёмных колючек и пятна у щеки
Подсказки снова читаются при тёмной теме телефона
Плашка «Сеть» больше не пропадает: она подскажет, что нужен Wi-Fi или что сегодня он уже там был
-->

## [1.4.0] - 2026-11-23

New places, a new kind and a fix from players (#9, #10, #12).

- Two new outing places (#9): the Antenna Loft, opened with a paper kite, and the SIM Tray, opened with a paperclip pick. Twelve finds in each, two of them wonders, and his notes from both; the kite and the pick hang on the tool rack in the nook, which now has five pegs. 86 finds in all.
- A new dish: poppy-seed roll (a seed, a rusk and honey).
- A new kind (#12): the otter, with a cream chin and a thick tail, sitting and curled up asleep.
- «Put it here» in the workshop works again (#10): the chosen furniture was lost because the weather's place name was saved under the same key and wrote over it. Old saves keep their place name.

<!-- tg
Два новых места для вылазок: Антенный чердак (нужен воздушный змей) и Лоток SIM-карты (нужна скрепка-отмычка), в каждом по 12 новых находок
Новый питомец — выдрёнок
Кнопка «Поставить» в мастерской снова работает: выбранная мебель больше не пропадает
-->

## [1.3.1] - 2026-11-20

- A request for new kinds of finds no longer comes when the open districts have next to nothing left to find, so a week's last request can always be done (#8). This week's is swapped for another at once.
- Releases now carry an AAB for Google Play too, with all the languages in it, so the in-app switch to Russian always finds its strings.

<!-- tg
Исправлено: если все находки уже собраны, Шуршик больше не просит «новые находки» – последнее задание недели всегда можно выполнить
-->

## [1.3.0] - 2026-11-13

Fixes and wishes from players (#2–#7).

- Outings (#2): he leaves as soon as the phone is locked or put away, not only when it is turned face down, and the face-down check is less fussy. While he is out and the screen is on, home shows how many minutes are left before he turns back, and he lets three minutes pass to put the phone down instead of one.
- Nights (#7): he falls asleep once the phone has lain dark for a quarter of an hour, so scrolling in bed after "to bed" no longer spoils the night; the night counts from then. A good night is five and a half hours with the screen on for ten minutes at most, an ordinary one four hours and half an hour.
- The kitchen (#3): a dish is eaten at once or put by in the pantry, and dishes in the pantry are given from the bowl later.
- The widget (#4) sends him where and for as long as is picked on the outings screen.
- He no longer looks cut in half as he breathes and walks (#5): he is dressed first and then moved as one picture, so hats and scarves keep in step with him, and breathing lifts him by a pixel below the scarf instead of stretching the sprite. The foxling also sleeps curled up anew, with one face.
- The scarf and the bell's ribbon (#6) go round the neck only, not across a tail or wings.
- Less scrolling, everywhere:
  - Home fits on one screen: this week's requests, the spring-clean, the Net and what to make next are small equal plates in one row under the actions, each opening its own sheet.
  - Outings: all five places in view at once as even rows (picture, name, how much is found or what to make first), the lengths as six equal buttons (15 to 90 and ∞), the log a sheet of its own; the place, the length, the time he'll be back and the button stay at the bottom. Nothing to swipe sideways, nothing cut off.
  - The workshop's cards are half as tall, the button beside the name; its four sections sit two by two, each with how many things are ready on it.
  - The tabs show the minutes left while he is out and how many things the workshop can make; the gauges say "hungry" and "glum" in words; the shelf reads out each find to a screen reader.
- Stroking him takes a tap on him, not anywhere in the nook.
- New pictures: all 62 finds, the icons, the five outing places and the nook's walls and floor are drawn with image generation through Codex (tools/gen.py) and shrunk into sprites by tools/art.py.

<!-- tg
Шуршик уходит гулять, как только заблокируешь телефон, а дома видно, сколько ещё можно смотреть в экран, пока он не повернул назад.
Ночь теперь начинается, когда отложишь телефон: полистать ленту перед сном больше не портит ночь.
На кухне можно готовить про запас в кладовку, а виджет отправляет туда и на столько, что выбрано в приложении.
Новые картинки: все находки, иконки, места для вылазок и стены домика нарисованы заново, а Шуршик больше не «разрезается» при дыхании, и шапка с шарфом двигаются вместе с ним.
-->

## [1.2.0] - 2026-11-11

- All eight kinds drawn anew, each with a shape of its own: the hedgehog in a coat of spines, the lop with long ears and a cotton tail, the moth with fern-like feelers and spotted wings, the foxling with a bushy white-tipped tail, the owlet with a facial disc and folded wings, the kit with a question-mark tail, the flitter on wide webbed wings. Each one also has its own way of curling up to sleep.
- Fur colours, a colour from a photo, patterns, clothes and every mood still fit every kind: he blinks, beams, gets dizzy and frowns when hungry on the new faces.
- The sheets were made with image generation through Codex and are cut into sprites by tools/cut.py.

<!-- tg
Все восемь зверьков нарисованы заново: у ёжика колючая шубка, у лисёнка пушистый хвост, у совёнка мягкие крылья, у мотылька усики-папоротники.
И у каждого свой сон: кто-то сворачивается клубком, кто-то укрывается крыльями.
Цвет шерсти, узоры, одёжки и настроения остались на месте и подходят всем.
-->

## [1.1.0] - 2026-11-08

Ideas from a player (#1).

- A weekly spring-clean: a week after the last one the glass gets dusty and he asks to wipe it. Sew a cloth in the workshop from three threads of any colour; he rubs the screen from the inside until it sparkles, the cloth wears through, and he is in a fine mood and sweeps something out of a corner.
- Trips into the Net: when the phone is on Wi-Fi, once a day, he can pop into the Net for ten minutes and come back with a piece of news of the world – 61 of them, from cat videos to a quarrel over a comma. Nothing is downloaded: the news is his own.
- Livelier letters: sentences are set in the round, hand-drawn Balsamiq Sans instead of the phone's plain face, and his own words in Neucha, like a pencilled note.
- Settings › StillCraft: a «Support Rustle» line that opens the StillCraft support page.

<!-- tg
Раз в неделю Шуршик просит устроить генеральную уборку: тряпочку шьют в мастерской из трёх ниток, а он трёт стекло изнутри, пока не заблестит.
Когда телефон в вай-фае, Шуршик раз в день может сбегать в Сеть и вернуться с новостями: про котов, погоду и спор из-за запятой.
Новые шрифты: текст – округлый, будто от руки, а реплики Шуршика – как записка карандашом.
В настройках появилась строчка «Поддержать Шуршика» – на дрова для печки и новые вылазки.
-->

## [1.0.0]

The first version.

- A creature living inside the phone: the battery is its stove, the camera its window; it reacts to charging, a low battery, darkness, sunlight, shaking, heat and full storage.
- Outings with the phone face down to five places, ended early by long screen time; free walks that end when the phone is picked up; a live notification.
- Nights on charge, graded by how dark the screen stayed, with a find from a dream.
- 62 finds, a workshop of 43 things (tools, furniture in five places, 21 clothes with try-on) and a kitchen of four dishes.
- Eight kinds of creature, eight colours or a colour from a photo, six patterns, character traits that grow from play.
- Mood and hunger that change an outing's haul, weekly requests, 67 achievements, ranks, a run of days, a morning present.
- A tilt maze, a home-screen widget, dark and light themes with five background colours, optional real weather in the window.
- First-visit hints on every screen. English and Russian.

<!-- tg
Шуршик — зверёк, который живёт внутри телефона: батарея у него печка, камера — окно на улицу.
Переверните телефон экраном вниз, и он уйдёт гулять по закоулкам и вернётся с находками.
Из находок мастерят инструменты, мебель и одёжку, а ночью он спит у печки, пока телефон заряжается.
-->
