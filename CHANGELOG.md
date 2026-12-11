# Changelog

## [3.0.0](https://github.com/modelix/modelix.editor/compare/2.0.1...3.0.0) (2026-12-11)


### ⚠ BREAKING CHANGES

* MPS 2024.1 and 2024.3 are not supported anymore.

### Features

* **projectional-editor:** cell parameters for notation components ([bd43a50](https://github.com/modelix/modelix.editor/commit/bd43a50f22f8e4fac1aa0fe96ed3c5d9947f664c))
* **projectional-editor:** context actions menu for adding node attributes ([f072211](https://github.com/modelix/modelix.editor/commit/f07221107807ac6c35664414e8e2f4064dd66398))
* **projectional-editor:** fit the context actions menu into the visible part of the editor ([31eadb1](https://github.com/modelix/modelix.editor/commit/31eadb1643fc104a6b251261c5ff3c7220475b32))
* **projectional-editor:** MPS intentions in the context actions menu ([fa2f74d](https://github.com/modelix/modelix.editor/commit/fa2f74d07e4a81b2fba33fb809240ab0a0f09ab5))
* **projectional-editor:** notations for the node attributes of baseLanguage ([8af1936](https://github.com/modelix/modelix.editor/commit/8af1936ed3cc2cbd67d2b5dc16370e0ad1d483a3))
* **projectional-editor:** operator precedence declared in the notation ([2009dfd](https://github.com/modelix/modelix.editor/commit/2009dfd4f02245a31393d1e216f4349d9d93473b))
* **projectional-editor:** quick fixes of the model checker in the context actions menu ([279065f](https://github.com/modelix/modelix.editor/commit/279065f75153e3644d75916d9de1cf48252383f3))
* **projectional-editor:** support node attributes ([dd75166](https://github.com/modelix/modelix.editor/commit/dd7516617a44aab69cab6d09f25dcfc0a6dfa868))
* **projectional-editor:** support node attributes ([e7ac2b9](https://github.com/modelix/modelix.editor/commit/e7ac2b9f39483deba619312a9f80bfe15914e666))
* **projectional-editor:** type code the way it is written in a text editor ([810bee8](https://github.com/modelix/modelix.editor/commit/810bee8569324825bcf2fc086648c8293f752019))


### Bug Fixes

* **deps:** update dependency com.microsoft.playwright:playwright to v1.64.0 ([#610](https://github.com/modelix/modelix.editor/issues/610)) ([2d2eef7](https://github.com/modelix/modelix.editor/commit/2d2eef7761f641dbf13f3d05888f06af5184765c))
* **deps:** update modelixbuildtools to v2.1.1 ([#599](https://github.com/modelix/modelix.editor/issues/599)) ([7ac3ec7](https://github.com/modelix/modelix.editor/commit/7ac3ec73e414fd3215e30a80af32132ec946e91d))
* **deps:** update pnpm to v11.28.11 ([#607](https://github.com/modelix/modelix.editor/issues/607)) ([5beba38](https://github.com/modelix/modelix.editor/commit/5beba38d33e1dc87c603bc6b1146b0e08ce8d132))
* **deps:** update pnpm to v11.28.6 ([#600](https://github.com/modelix/modelix.editor/issues/600)) ([3832de7](https://github.com/modelix/modelix.editor/commit/3832de763e830632a815b5adc08d4bf317215eaa))
* **deps:** update pnpm to v11.28.8 ([#604](https://github.com/modelix/modelix.editor/issues/604)) ([1697b93](https://github.com/modelix/modelix.editor/commit/1697b931e21b58d185e31efc02600f0df0a93a3d))
* **deps:** update pnpm to v11.28.9 ([#605](https://github.com/modelix/modelix.editor/issues/605)) ([99d254d](https://github.com/modelix/modelix.editor/commit/99d254dda753b6af8a4ab5f12abdb2c533eb979c))
* **mps-plugin:** bundle the Kotlin stdlib 2.2 with the plugins ([658fa6f](https://github.com/modelix/modelix.editor/commit/658fa6f809c56fcdfe5f6efc2eaeb87945007da3))
* **mps-plugin:** don't block the MPS shutdown while a web editor page is open ([288fecf](https://github.com/modelix/modelix.editor/commit/288fecfb9fe20b1b8c31577b29c25e61110be885))
* **mps-plugin:** don't check a deleted node as a root node ([a194e60](https://github.com/modelix/modelix.editor/commit/a194e604672633c03acfabba4739061da7bfddab))
* **mps-plugin:** every child of a wrapped node has a containment link ([1acb465](https://github.com/modelix/modelix.editor/commit/1acb465947b0b62f34e46829721b4cfbf8f9ee88))
* **mps-plugin:** offer only the concepts of the languages a model uses ([72d8a0c](https://github.com/modelix/modelix.editor/commit/72d8a0c0c58d28748917d9da3023f663885de227))
* **mps-plugin:** support user objects, setReference and broken references on wrapped nodes ([36825c5](https://github.com/modelix/modelix.editor/commit/36825c5c17afdc1ef0beaf2242d48b3621001dc6))
* **mps-plugin:** the containment link of a wrapped node is the one MPS uses ([d3f59cb](https://github.com/modelix/modelix.editor/commit/d3f59cb6a657f4acfa4f54d822fcfb09b931a0b2))
* **mps-plugin:** write a reference target as its MPS presentation ([7f275cc](https://github.com/modelix/modelix.editor/commit/7f275cccdfd93948c6bd0c43accecdb85a169728))
* **projectional-editor:** keep side transforms when the completion pattern changes ([6632a57](https://github.com/modelix/modelix.editor/commit/6632a5741fb50ac8efb15426491bee762e11ce11))


### Performance Improvements

* **projectional-editor:** run the MPS model checkers in the background ([daa49d7](https://github.com/modelix/modelix.editor/commit/daa49d7e9b1ff50e4f33dd2580221e84c62029fc))


### Code Refactoring

* **projectional-editor:** share baseLanguage wrappers with cell parameters ([6866816](https://github.com/modelix/modelix.editor/commit/68668161d62de900247fcd8a2b4c943954a8f726))


### Build System

* Kotlin 2.4 and modelix.core 21 ([58b73e8](https://github.com/modelix/modelix.editor/commit/58b73e8883673a7c10723faf32c73861b814ca49))

## [2.0.1](https://github.com/modelix/modelix.editor/compare/2.0.0...2.0.1) (2026-10-09)


### Bug Fixes

* connect to the text and image editors through the workspace instance proxy ([c89968d](https://github.com/modelix/modelix.editor/commit/c89968db56ab0273374bcf1450bfe23cec4b27df))
* **deps:** update dependency org.slf4j:slf4j-api to v2.0.20 ([#592](https://github.com/modelix/modelix.editor/issues/592)) ([f6c220b](https://github.com/modelix/modelix.editor/commit/f6c220bec83bb02d7870ed06a88d1ee2604add97))
* **deps:** update pnpm to v11.28.4 ([#593](https://github.com/modelix/modelix.editor/issues/593)) ([4e6088f](https://github.com/modelix/modelix.editor/commit/4e6088f66cb90e91e4435da2d966b7ba830ad15c))
* **projectional-editor:** connect to the text editor through the workspace instance proxy ([ebbc586](https://github.com/modelix/modelix.editor/commit/ebbc586310779cd64ecae040507169e719c896ed))
* **react:** connect to the image editor through the workspace instance proxy ([4a58128](https://github.com/modelix/modelix.editor/commit/4a58128f0785c07077dc1a450b7daf01450bb974))

## [2.0.0](https://github.com/modelix/modelix.editor/compare/1.21.0...2.0.0) (2026-10-01)


### ⚠ BREAKING CHANGES

* The published libraries are compiled with Kotlin 2.3.

### Features

* **projectional-editor:** reusable parts of a notation ([d5dc865](https://github.com/modelix/modelix.editor/commit/d5dc86536dfc5dbf44c8e687bb2e880775197b11))
* **projectional-editor:** reusable parts of a notation ([6db5c79](https://github.com/modelix/modelix.editor/commit/6db5c79e98bdcd55472c9bd5faae8436c76261f3))
* **projectional-editor:** sensible defaults for reference cells ([8df7fd3](https://github.com/modelix/modelix.editor/commit/8df7fd399de589f962c601abcc21a03c8abbc0af))
* **projectional-editor:** sensible defaults for reference cells ([80369da](https://github.com/modelix/modelix.editor/commit/80369da000764dbb521ff53de785a5f5e579f670))


### Bug Fixes

* **deps:** lock file maintenance ([#577](https://github.com/modelix/modelix.editor/issues/577)) ([362b15e](https://github.com/modelix/modelix.editor/commit/362b15e68cc2404de3bc70d029e38731fcbf06e4))
* **deps:** lock file maintenance ([#578](https://github.com/modelix/modelix.editor/issues/578)) ([a41934c](https://github.com/modelix/modelix.editor/commit/a41934c025007fddeaa80632c41cc8a2e8c5227f))
* **deps:** lock file maintenance ([#580](https://github.com/modelix/modelix.editor/issues/580)) ([38580ba](https://github.com/modelix/modelix.editor/commit/38580ba87fdb04c1bf881b7504875832bb3f5c63))
* **deps:** lock file maintenance ([#582](https://github.com/modelix/modelix.editor/issues/582)) ([3f71a1d](https://github.com/modelix/modelix.editor/commit/3f71a1d4b040113f96c0ca28e1520606258a49ff))
* **deps:** lock file maintenance ([#585](https://github.com/modelix/modelix.editor/issues/585)) ([f098b03](https://github.com/modelix/modelix.editor/commit/f098b03f87b9ede2060b42acb35808a12696f59f))
* **deps:** lock file maintenance ([#586](https://github.com/modelix/modelix.editor/issues/586)) ([5256856](https://github.com/modelix/modelix.editor/commit/5256856685c683a194ba3c7e72aa00dd00bbdcee))
* **deps:** lock file maintenance ([#587](https://github.com/modelix/modelix.editor/issues/587)) ([1499d30](https://github.com/modelix/modelix.editor/commit/1499d30ebe793143b6b4c8ddd3682857c6f2d5f8))
* **deps:** lock file maintenance ([#588](https://github.com/modelix/modelix.editor/issues/588)) ([3825608](https://github.com/modelix/modelix.editor/commit/38256086c5b47c6f7e94a75e37d491f08c3f5d42))
* **deps:** lock file maintenance ([#589](https://github.com/modelix/modelix.editor/issues/589)) ([adb282d](https://github.com/modelix/modelix.editor/commit/adb282dc408cb2a36157d4e1d3443c3325aa9bb4))
* **deps:** update dependency org.jetbrains.kotlinx:kotlinx-collections-immutable to v0.5.2 ([#567](https://github.com/modelix/modelix.editor/issues/567)) ([4d574a9](https://github.com/modelix/modelix.editor/commit/4d574a94724f8cc70bd63b7c0976c4faad2dffd9))
* **deps:** update dependency org.slf4j:slf4j-api to v2.0.19 ([#575](https://github.com/modelix/modelix.editor/issues/575)) ([cf952ba](https://github.com/modelix/modelix.editor/commit/cf952ba2de16f348e6d767f52f9d0687460243ff))
* **deps:** update modelixcore to v19.4.1 ([#570](https://github.com/modelix/modelix.editor/issues/570)) ([ff9a9b7](https://github.com/modelix/modelix.editor/commit/ff9a9b7314ff422d91e9902fa2a690035bb79b3b))
* **deps:** update pnpm to v11.24.0 ([#571](https://github.com/modelix/modelix.editor/issues/571)) ([ed7f102](https://github.com/modelix/modelix.editor/commit/ed7f102bc4c8d1d9dcc388e8753dbfeb8589be04))
* **deps:** update pnpm to v11.25.0 ([#576](https://github.com/modelix/modelix.editor/issues/576)) ([7de2c29](https://github.com/modelix/modelix.editor/commit/7de2c299095f71d79c77b83516011206d9c4281f))
* **deps:** update pnpm to v11.26.0 ([#579](https://github.com/modelix/modelix.editor/issues/579)) ([ec6a269](https://github.com/modelix/modelix.editor/commit/ec6a269a4807462570acf253a0a9252f1418acb5))
* **deps:** update pnpm to v11.27.0 ([#581](https://github.com/modelix/modelix.editor/issues/581)) ([965e447](https://github.com/modelix/modelix.editor/commit/965e4479787444c5b8978c91f2b2401265262a65))
* **deps:** update pnpm to v11.27.1 ([#584](https://github.com/modelix/modelix.editor/issues/584)) ([ac4face](https://github.com/modelix/modelix.editor/commit/ac4faced302bad1777f413058c22984085f78654))
* **mps-plugin:** bundle the Kotlin stdlib of the Kotlin Gradle plugin again ([bc0c357](https://github.com/modelix/modelix.editor/commit/bc0c3574792b26d23c34fabb7ff52ef06a1453d7))


### Code Refactoring

* **projectional-editor:** share the repeated cells of the baseLanguage notations ([058c847](https://github.com/modelix/modelix.editor/commit/058c84764cbf2c57c04d4ac7fcd02928c13c61a6))


### Build System

* migrate to Gradle 9.8 and IntelliJ Platform Gradle Plugin 2.x ([a56b469](https://github.com/modelix/modelix.editor/commit/a56b46942a10651731f2669161c885b53e25814c))

## [1.21.0](https://github.com/modelix/modelix.editor/compare/1.20.0...1.21.0) (2026-08-28)


### Features

* **projectional-editor:** derive notations for the baseLanguage companion languages ([50510a5](https://github.com/modelix/modelix.editor/commit/50510a55585921b9e56553544322a4e59f9a982c))
* **projectional-editor:** drop MPS 2023.3 and restore the derived notations ([f5fc700](https://github.com/modelix/modelix.editor/commit/f5fc700bca498789e470392e60335efefb442e8b))
* **projectional-editor:** express MPS's conditional cells as choices and optional groups ([7c451bc](https://github.com/modelix/modelix.editor/commit/7c451bc3d56730e77ba2d02cbce489b11ca58c60))
* **projectional-editor:** express MPS's conditional cells as choices and optional groups ([f9bceda](https://github.com/modelix/modelix.editor/commit/f9bcedaf4c12aba3354cc4b4fbec5225ec1988e8))
* **projectional-editor:** give the baseLanguage notations the placeholders MPS uses ([7b02436](https://github.com/modelix/modelix.editor/commit/7b02436381ab12d4375d8f2181dabb6ff2d55ccd))
* **projectional-editor:** inherit notations from the super concept ([6aef4c3](https://github.com/modelix/modelix.editor/commit/6aef4c3f14d76ad5582785a4ea4bb4a9578168f4))
* **projectional-editor:** let a notation set the placeholder of an empty child link ([eff22b9](https://github.com/modelix/modelix.editor/commit/eff22b9dc6539e5f358f65dfbc2e7bd8e35ae584))
* **projectional-editor:** let a notation set the placeholder of an empty child link ([0c83577](https://github.com/modelix/modelix.editor/commit/0c8357764f3d029a123949794a8a5aa99016e312))
* **projectional-editor:** map the alias editor component to ConceptAliasCell ([d6f5b55](https://github.com/modelix/modelix.editor/commit/d6f5b55da3b09434479072829c26a1696547022b))
* **projectional-editor:** navigate to reference targets with Cmd/Ctrl+click ([becac3d](https://github.com/modelix/modelix.editor/commit/becac3d9a0c77466189dd8e1a80c076cb5271dec))
* **projectional-editor:** notations for the languages used with baseLanguage ([6d4414c](https://github.com/modelix/modelix.editor/commit/6d4414c232c5c70be3940e9dbaeb8862fe373fce))
* **projectional-editor:** open a reference target of another root node in a new browser tab ([71b2e94](https://github.com/modelix/modelix.editor/commit/71b2e940833c58ce81c39dfbd5a8729353117b7d))
* **projectional-editor:** translate block layout, flags and optional cells ([47c45e3](https://github.com/modelix/modelix.editor/commit/47c45e3352f00319d8aefc071cd5a8290f4de5e2))


### Bug Fixes

* **deps:** update dependency com.microsoft.playwright:playwright to v1.62.0 ([#558](https://github.com/modelix/modelix.editor/issues/558)) ([8b269f6](https://github.com/modelix/modelix.editor/commit/8b269f62e74ad29edefd611778a7a94c71f2655d))
* **mps-plugin:** declare the image editor's dependency on the shared libraries plugin ([c56cba6](https://github.com/modelix/modelix.editor/commit/c56cba6e2fbced3b379883a98ac29bb5c739cfa7))
* **mps-plugin:** make the equality of the model wrapper symmetric ([e24c148](https://github.com/modelix/modelix.editor/commit/e24c1487a33f3edcef5406ad48fb855bf81f7510))
* **mps-plugin:** release the registered listeners and servers on dispose ([b7fc058](https://github.com/modelix/modelix.editor/commit/b7fc0582ba3ecdecfdae981a6fbf1b4eaa71524f))
* **projectional-editor:** drop the indent cells that may not sit where they did ([e25482f](https://github.com/modelix/modelix.editor/commit/e25482f5927fd31922707603f39b2db578a54c00))
* **projectional-editor:** drop the notation of a concept MPS 2023.3 does not have ([7a6ae16](https://github.com/modelix/modelix.editor/commit/7a6ae1628dbf80dc5101734c99ec611342a0978d))
* **projectional-editor:** keep the concepts that are not typed out of the menu ([3677c3f](https://github.com/modelix/modelix.editor/commit/3677c3fd1f4abce8487c25567682f0215b847025))
* **projectional-editor:** park the derived notations until the grammar can hold them ([e1bbfc9](https://github.com/modelix/modelix.editor/commit/e1bbfc9fe046e890986c1c523cdc7a2480091919))
* **projectional-editor:** register the RPC serialization of the HttpClient ([38aa727](https://github.com/modelix/modelix.editor/commit/38aa727c7bad70d621837a755357ca2af5d59bb0))
* **projectional-editor:** remove the HexLongLiteral notation again ([8ca5cdd](https://github.com/modelix/modelix.editor/commit/8ca5cdd8604247c685aa64978c3d9996e2fdbb3b))
* **projectional-editor:** render changes that were made in MPS ([da0a472](https://github.com/modelix/modelix.editor/commit/da0a472f8e5bcaf71dd64b5052d2bf109e7b02c3))
* **projectional-editor:** restore the standalone editor page ([f189409](https://github.com/modelix/modelix.editor/commit/f189409eeb043f3ef2bc36f1eb796a1eb9b46917))
* **projectional-editor:** stop generating notations that only add grammar ambiguity ([5b8b24e](https://github.com/modelix/modelix.editor/commit/5b8b24e104da16ff8aa518f76ba1e6e2b40776be))
* show model changes made in MPS in the web editor ([23fff66](https://github.com/modelix/modelix.editor/commit/23fff669b2a45eb9d8f13514dfac4183c8c0ba6a))

## [1.20.0](https://github.com/modelix/modelix.editor/compare/1.19.0...1.20.0) (2026-08-21)


### Features

* **mps-plugin:** computed colors in the notation language ([1319cb8](https://github.com/modelix/modelix.editor/commit/1319cb84628597542cd511968085495daef2a28a))
* **mps-plugin:** font styles in the notation language ([27be0d6](https://github.com/modelix/modelix.editor/commit/27be0d6f7a9b70ab2bd5e29ab89eaf5a6a1f46a1))
* **mps-plugin:** label cells in the notation language ([fdf74b1](https://github.com/modelix/modelix.editor/commit/fdf74b1cad73b52ed99183ec9e0ff9f98e31a6df))
* **mps-plugin:** syntax coloring for the baseLanguage notation ([f1d491e](https://github.com/modelix/modelix.editor/commit/f1d491eaf89c5b0df6633e06906fb827aa9fad14))
* **mps-plugin:** syntax coloring for the remaining baseLanguage concepts ([4ddcf7e](https://github.com/modelix/modelix.editor/commit/4ddcf7e113eb161d89bb2a33160bfe9a8ede421f))
* **mps-plugin:** text and background color styles in the notation language ([6e0ec78](https://github.com/modelix/modelix.editor/commit/6e0ec78cb83658423ef3c7e56ffe248bbfaf3ba4))
* **projectional-editor:** font styles for text cells ([03fc783](https://github.com/modelix/modelix.editor/commit/03fc783f6767e83b856b96b8973b58e67232423a))
* **projectional-editor:** style labels as inline hints ([ef24194](https://github.com/modelix/modelix.editor/commit/ef241947c8fab04924ee864263f02f3c5531008b))
* show all model checker messages, including on nodes without a visible cell ([44fa9c0](https://github.com/modelix/modelix.editor/commit/44fa9c09c54be97f26107e1ce60dececf07cfab1))
* show model checker errors in the projectional editor ([82a53e0](https://github.com/modelix/modelix.editor/commit/82a53e0aa220486d8daa9c73e938cfe959fbc741))
* underline the whole cell range of a node-level check message ([8ef4663](https://github.com/modelix/modelix.editor/commit/8ef466392bdd43f02ffcbb7b9f210ca6c30dffb9))


### Bug Fixes

* **deps:** update commitlint monorepo to v20.5.3 ([#542](https://github.com/modelix/modelix.editor/issues/542)) ([f8bd041](https://github.com/modelix/modelix.editor/commit/f8bd041eba4111671f573c6d70521a3a4b4b1528))
* **deps:** update dependency org.jetbrains.kotlinx:kotlinx-collections-immutable to v0.5.1 ([#544](https://github.com/modelix/modelix.editor/issues/544)) ([04adf6b](https://github.com/modelix/modelix.editor/commit/04adf6b274669381f1d26af315d9668ad1cfae40))
* **deps:** update plugin com.dorongold.task-tree to v4.0.2 ([#553](https://github.com/modelix/modelix.editor/issues/553)) ([2b7dfe7](https://github.com/modelix/modelix.editor/commit/2b7dfe70191809915c4a39cecb24dc8d05c107fb))
* don't shift line text when the gutter marks an error or warning ([3dbcc22](https://github.com/modelix/modelix.editor/commit/3dbcc227f6a9ad4215dd1a3e24f6b428630c0a50))
* don't underline indentation inside a message's cell range ([1926f0a](https://github.com/modelix/modelix.editor/commit/1926f0ad2888974fbf3ac979a22d42198dac61a5))
* eliminate false model checker errors from wrapper node identity ([3af3e93](https://github.com/modelix/modelix.editor/commit/3af3e935244e195a849795c12c0b280c54271893))
* implement FlagCellTemplate.getInstantiationActions ([b2d2066](https://github.com/modelix/modelix.editor/commit/b2d206629afb0c0f95980dea18b474b3d694d52c))
* make ModelixNodeAsMPSNode a real jetbrains.mps.smodel.SNode ([8882f03](https://github.com/modelix/modelix.editor/commit/8882f03d7d7fba1ed57e634c5de56b032aa16f57))
* model checker failed on nodes wrapped as MPS nodes ([dd14925](https://github.com/modelix/modelix.editor/commit/dd149258b09576039d3ee4f055e71aa56899fcd9))
* **projectional-editor:** read inheriting cell properties from the closest ancestor ([4efe05e](https://github.com/modelix/modelix.editor/commit/4efe05e74bddfc15425968dd8ab4b034b2151aaf))
* **projectional-editor:** render modelAccess cells instead of a placeholder ([de7d70e](https://github.com/modelix/modelix.editor/commit/de7d70edc2b8fe2397d2b7fea13303431ada6f77))
* **projectional-editor:** run withNode blocks before the template is read ([ed3cf17](https://github.com/modelix/modelix.editor/commit/ed3cf176a3a3b2b931c90d872c8a520b6fcabcbc))


### Performance Improvements

* more fine-grained caching in IncrementalModelChecker ([945cf5c](https://github.com/modelix/modelix.editor/commit/945cf5c937794d64d71f7858a67b77134715cadb))
* **mps-plugin:** generate lambdas instead of closures in the notation generator ([7b4d414](https://github.com/modelix/modelix.editor/commit/7b4d4148e7f90df5ec4a27ab20c112129283c26d))


### Code Refactoring

* attach each check message to a single cell; underline the range while rendering ([bacfc87](https://github.com/modelix/modelix.editor/commit/bacfc87a96633e40351f9af798bb288d1f59799a))
* remove unused helpers from IncrementalModelChecker ([2844109](https://github.com/modelix/modelix.editor/commit/28441098222fe4f4093e0207a08ce7df1196e580))
