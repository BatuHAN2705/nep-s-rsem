package com.example.data

object RecipeDatabasePart3 {
  val list = listOf(
    // 51
    Recipe(
      id = "tarhana_corbasi",
      title = "Ev Yapımı Kışlık Tarhana Çorbası",
      description = "Yazdan fermente edilip kurutulmuş tarhananın sarımsaklı, salçalı ve tereyağlı nane sosuyla pişen şifa kaynağı.",
      prepTimeMinutes = 5,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 165,
      tags = listOf("Hızlı", "Ekonomik", "Çorba", "Şifa"),
      wikiTitle = "Tarhana_çorbası",
      enWikiTitle = "Tarhana",
      imageSearchQuery = "Tarhana corbasi Turkish soup",
      emoji = "🍲",
      ingredients = listOf(
        RecipeIngredient("tarhana", "Ev Yapımı Tarhana", "4 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("nane", "Kuru Nane", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 çay kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tarhanayı 1 su bardağı oda sıcaklığında suyla 10 dakika önceden ıslatıp açın.",
        "Tencerede tereyağı, sarımsak ve salçayı kavurun, üzerine ıslatılmış tarhanayı ve 5 bardak suyu ekleyin.",
        "Sürekli karıştırarak kaynamaya bırakın, kıvam alınca nane ile servis edin."
      ),
      chefTip = "Topaklanmaması için tarhanayı mutlaka soğuk veya ılık suyla önceden açın.",
      aiChefInsight = "Et suyuyla pişirirseniz lezzeti ve besin değeri iki katına çıkar."
    ),

    // 52
    Recipe(
      id = "dugun_corbasi",
      title = "Geleneksel Terbiyeli Düğün Çorbası",
      description = "Yumuşacık didilmiş kuzu eti, yumurta sarılı limonlu yoğurt terbiyesi ve kırmızı biberli tereyağı sosu.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 40,
      difficulty = "Orta",
      defaultServings = 6,
      caloriesPerServing = 235,
      tags = listOf("Geleneksel", "Çorba", "Et Yemeği"),
      wikiTitle = "Düğün_çorbası",
      imageSearchQuery = "Dugun corbasi Turkish wedding soup",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("kuzu_gerdan", "Kuzu Gerdan", "400 gram haşlanmış didilmiş", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("yogurt", "Yoğurt", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yumurta", "Yumurta Sarısı", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("limon", "Limon Suyu", "Yarım limon", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pul_biber", "Pul Biber", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kuzu gerdanı haşlayıp suyunu süzün ve etlerini ince ince didin.",
        "Yoğurt, un, yumurta sarısı ve limon suyunu pürüzsüz çırpıp ılık et suyuyla temperleyerek tencereye ekleyin.",
        "Didilmiş etleri ekleyip 5 dakika kaynatın, tereyağlı kırmızı biber sosuyla sunun."
      ),
      chefTip = "Terbiyenin kesilmemesi için sıcak çorba suyundan kepçeyle alıp terbiyeye yavaşça karıştırın.",
      aiChefInsight = "Kuzu gerdan yerine dana incik veya haşlanmış tavuk buduyla da yapabilirsiniz."
    ),

    // 53
    Recipe(
      id = "iskembe_corbasi",
      title = "Sarımsaklı Sirkeli İşkembe Çorbası",
      description = "Lokum gibi haşlanmış işkembe, ipeksi yumurtalı terbiyesi ve olmazsa olmaz sarımsaklı sirke sosuyla.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 50,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 215,
      tags = listOf("Geleneksel", "Çorba", "Şifa"),
      wikiTitle = "İşkembe_çorbası",
      enWikiTitle = "Tripe_soup",
      imageSearchQuery = "Iskembe corbasi Turkish tripe soup",
      emoji = "🍲",
      ingredients = listOf(
        RecipeIngredient("iskembe", "Temizlenmiş İşkembe", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sarimsak", "Sarımsak", "5 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("uzum_sirkesi", "Üzüm Sirkesi", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta Sarısı", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yogurt", "Yoğurt", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Temizlenmiş işkembeyi düdüklüde yumuşayana kadar haşlayın ve küçük küpler halinde doğrayın.",
        "Un, yoğurt ve yumurta sarısıyla terbiye hazırlayıp haşlama suyuna yedirin, doğranmış işkembeleri ekleyin.",
        "Sarımsaklı sirke ve tereyağlı pul biber sosuyla sıcak servis edin."
      ),
      chefTip = "Haşlama suyuna yarım limon kabuğu atmak kokuyu tamamen dengeler.",
      aiChefInsight = "Yanında kızarmış ekmek ve acı biber turşusuyla lokanta keyfi verir."
    ),

    // 54
    Recipe(
      id = "kelle_paca_corbasi",
      title = "Kolajen Deposu Kelle Paça Çorbası",
      description = "Saatlerce ağır ateşte pişen kemikli et suyu, terbiyeli kıvamı ve bol sarımsaklı limonlu sosu.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 60,
      difficulty = "Orta",
      defaultServings = 5,
      caloriesPerServing = 270,
      tags = listOf("Geleneksel", "Çorba", "Şifa"),
      wikiTitle = "Kelle_paça",
      enWikiTitle = "Khash_(dish)",
      imageSearchQuery = "Kelle paca Turkish soup",
      emoji = "🍖",
      ingredients = listOf(
        RecipeIngredient("kelle_paca", "Kelle Paça Eti", "500 gram haşlanmış", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sarimsak", "Sarımsak", "6 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("uzum_sirkesi", "Üzüm Sirkesi", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kelle paça etini kendi kemik suyunda iyice yumuşayana dek haşlayıp didikleyin.",
        "Tereyağında unu hafifçe kavurun, süzülen et suyunu ekleyip pürüzsüz kıvama getirin.",
        "Etleri ilave edip sarımsaklı sirke ve limonla servis yapın."
      ),
      chefTip = "Kısık ateşte uzun süre kaynatılan kemik suyu doğal kolajen kıvamı verir.",
      aiChefInsight = "Karabiber ve pul biberle kış aylarının en güçlü bağışıklık desteğidir."
    ),

    // 55
    Recipe(
      id = "beyran_corbasi",
      title = "Gaziantep Usulü Beyran Çorbası",
      description = "Tel tel ayrılan kuzu gerdan eti, pirinç, yoğun et suyu, sarımsak ve acı biberin yüksek ateşte buluşması.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 50,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 340,
      tags = listOf("Geleneksel", "Et Yemeği", "Çorba", "Şifa"),
      wikiTitle = "Beyran_çorbası",
      enWikiTitle = "Beyran",
      imageSearchQuery = "Beyran Gaziantep Turkish soup",
      emoji = "🔥",
      ingredients = listOf(
        RecipeIngredient("kuzu_gerdan", "Kuzu Gerdan", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pirinc", "Pirinç", "Yarım su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sarimsak", "Sarımsak", "5 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pul_biber", "Pul Biber", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kuzu gerdanı haşlayıp suyunu ayırın ve etleri iri parçalar halinde didikleyin.",
        "Sahanın dibine tereyağı, sarımsak, biber salçası, haşlanmış pirinç ve kuzu etini koyun.",
        "Üzerine kaynar et suyunu ve pul biberi ekleyip yüksek ateşte 3 dakika fokurdatarak servis edin."
      ),
      chefTip = "Bakır veya çelik sahanda porsiyonluk kaynatmak orijinal Gaziantep yöntemidir.",
      aiChefInsight = "Servis sırasında taze sıkılmış limon suyu aromasını parlatır."
    ),

    // 56
    Recipe(
      id = "yuksuk_corbasi",
      title = "Adana Yöresi Yüksük Çorbası",
      description = "Minik kıymalı mantı taneleri, haşlanmış nohut, salçalı naneli sos ve limon ekşiliğiyle tam bir ana öğün.",
      prepTimeMinutes = 25,
      cookTimeMinutes = 25,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 295,
      tags = listOf("Geleneksel", "Çorba", "Et Yemeği"),
      wikiTitle = "Yüksük_çorbası",
      imageSearchQuery = "Yuksuk corbasi manti chickpea soup",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("nohut", "Haşlanmış Nohut", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kiyma", "Dana Kıyma", "150 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("un", "Buğday Unu", "1.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Tereyağında salça ve naneyi kavurup sıcak su veya et suyu ile kaynatın.",
        "Hazır veya ev yapımı minik mantıları ve haşlanmış nohutları tencereye atıp 15 dakika pişirin.",
        "Ocaktan almaya yakın limon suyunu ekleyip sıcak servis edin."
      ),
      chefTip = "Nohutları önceden haşlayıp buzluğa atarsanız 15 dakikada çorbayı hazırlarsınız.",
      aiChefInsight = "Sumak ekşisi kullanarak Adana yöresine özgü mayhoş tadı yakalayabilirsiniz."
    ),

    // 57
    Recipe(
      id = "bal_kabagi_corbasi",
      title = "Zencefilli Kremalı Bal Kabağı Çorbası",
      description = "Fırınlanmış tatlı bal kabağı, havuç, patates ve taze zencefilin ipeksi krema ile kadifemsi uyumu.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 180,
      tags = listOf("Vejetaryen", "Çorba", "Glutensiz", "Şifa"),
      enWikiTitle = "Pumpkin_soup",
      imageSearchQuery = "Creamy pumpkin soup ginger",
      emoji = "🎃",
      ingredients = listOf(
        RecipeIngredient("bal_kabagi", "Bal Kabağı", "500 gram küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "1 adet", true, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("taze_zencefil", "Taze Zencefil", "1 tatlı kaşığı rende", true, IngredientCategory.SEBZE),
        RecipeIngredient("krema", "Sıvı Krema", "Yarım paket", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Tereyağında soğanı, zencefili, havucu, patatesi ve bal kabağını 5 dakika kavurun.",
        "Üzerini geçecek kadar sıcak su ekleyip sebzeler yumuşayana dek haşlayın.",
        "El blenderından geçirip kremayı ilave edin ve bir taşım kaynatın."
      ),
      chefTip = "Bal kabaklarını önceden fırında közlerseniz çorba karamelize bir lezzet kazanır.",
      aiChefInsight = "Krema kullanmak istemezseniz 1 su bardağı sütle de hafif bir kıvam yakalarsınız."
    ),

    // 58
    Recipe(
      id = "adana_kebap",
      title = "Zırh Kıymalı Orijinal Adana Kebap",
      description = "Kapya biber, pul biber ve kuyruk yağı ile yoğrulup şişte pişen köz kokulu Güneydoğu klasiği.",
      prepTimeMinutes = 25,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 490,
      tags = listOf("Geleneksel", "Et Yemeği", "Kebap"),
      wikiTitle = "Adana_kebabı",
      enWikiTitle = "Adana_kebabı",
      imageSearchQuery = "Adana kebab Turkish grill",
      emoji = "🍢",
      ingredients = listOf(
        RecipeIngredient("kuzu_kiyma", "Kuzu Kıyma (Orta Yağlı)", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("kirmizi_biber", "Kapya Biber", "1 adet çok ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("pul_biber", "Pul Biber", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("isot", "İsot", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pide_ekmegi", "Lavaş / Tırnak Pide", "4 adet", false, IngredientCategory.DIGER)
      ),
      steps = listOf(
        "İnce kıyılmış kapya biberin suyunu sıkıp kuzu kıyma, pul biber, isot ve tuzla 10 dakika yoğurun.",
        "Harç dinlendikten sonra yassı şişlere veya fırın ızgarasına dizip yüksek ısıda pişirin.",
        "Lavaşların arasına alıp közlenmiş biber, domates ve sumaklı soğanla servis edin."
      ),
      chefTip = "Kıymayı yoğurduktan sonra buzdolabında en az 1 saat dinlendirmek etin dağılmasını önler.",
      aiChefInsight = "Evde mangal yoksa döküm ızgara tavada veya fırın ızgara modunda harika pişer."
    ),

    // 59
    Recipe(
      id = "urfa_kebap",
      title = "Acısız Geleneksel Urfa Kebap",
      description = "Karabiber ve kaya tuzuyla harmanlanan yumuşak kuzu kıymasından közde veya ızgarada pişen enfes kebap.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 470,
      tags = listOf("Geleneksel", "Et Yemeği", "Kebap", "Glutensiz"),
      wikiTitle = "Urfa_kebabı",
      imageSearchQuery = "Urfa kebab Turkish minced lamb",
      emoji = "🍢",
      ingredients = listOf(
        RecipeIngredient("kuzu_kiyma", "Kuzu Kıyma", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("karabiber", "Karabiber", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("sogan", "Kuru Soğan", "2 adet piyazlık", false, IngredientCategory.SEBZE),
        RecipeIngredient("sumak", "Sumak", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("domates", "Domates", "2 adet közlemelik", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Kuzu kıymayı karabiber ve tuzla özleşene kadar soğuk ellerle yoğurun ve buzdolabında dinlendirin.",
        "Şişlere geçirip közde veya döküm tavada her iki yüzü kızarana dek pişirin.",
        "Sumaklı soğan salatası ve közlenmiş domates eşliğinde servis yapın."
      ),
      chefTip = "Urfa kebap içine soğan veya sarımsak konmaz, sadece etin doğal lezzeti öne çıkar.",
      aiChefInsight = "Yanında köpüklü ayran ve tırnak pide ile doyurucu bir akşam menüsü oluşturur."
    ),

    // 60
    Recipe(
      id = "iskender_kebap",
      title = "Ev Usulü Bursa İskender Kebap",
      description = "Tırnak pide küpleri üzerinde ince dilimlenmiş yaprak et, domates sosu, kızgın tereyağı ve yoğurt.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 25,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 580,
      tags = listOf("Geleneksel", "Et Yemeği", "Kebap"),
      wikiTitle = "İskender_kebap",
      enWikiTitle = "İskender_kebap",
      imageSearchQuery = "Iskender kebab Bursa Turkish",
      emoji = "🥩",
      ingredients = listOf(
        RecipeIngredient("dana_biftek", "Dana Antrikot / Yaprak Et", "500 gram ince dilim", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pide_ekmegi", "Tırnak Pide", "2 adet küp doğranmış", false, IngredientCategory.DIGER),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yogurt", "Köy Yoğurdu", "1 büyük kase", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("biber", "Yeşil Biber", "4 adet közlemelik", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Eti buzlukta 30 dakika sertleştirip çok ince yapraklar halinde dilimleyin ve yüksek ateşte soteleyin.",
        "Tereyağının yarısıyla domates salçasını ve sıcak suyu kaynatıp koyu bir sos hazırlayın.",
        "Tabağa ısıtılmış pide küplerini, etleri, sosu ve yanına yoğurdu koyup üzerine kızgın tereyağı gezdirin."
      ),
      chefTip = "Eti yaprak gibi ince doğramak için yarı donuk haldeyken keskin bir bıçak kullanın.",
      aiChefInsight = "Pideleri et suyuna veya tereyağlı sosuna hafifçe batırarak yumuşatabilirsiniz."
    ),

    // 61
    Recipe(
      id = "tas_kebabi",
      title = "Lokanta Usulü Patatesli Tas Kebabı",
      description = "Arpacık soğan, patates, havuç ve bezelye ile ağır ateşte lokum gibi pişen klasik sulu et yemeği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 45,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 410,
      tags = listOf("Geleneksel", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Tas_kebabı",
      enWikiTitle = "Tas_kebab",
      imageSearchQuery = "Tas kebabi Turkish beef stew",
      emoji = "🥘",
      ingredients = listOf(
        RecipeIngredient("kusbasi", "Dana Kuşbaşı", "450 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("arpack_sogan", "Arpacık Soğan", "10 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("bezelye", "Bezelye", "1 çay bardağı", true, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kuşbaşı etleri tereyağında mühürleyip suyunu salıp çekene dek kavurun.",
        "Arpacık soğanları ve salçayı ekleyip kavurduktan sonra sıcak suyla etleri 30 dakika kısık ateşte pişirin.",
        "Küp patates, havuç ve bezelyeleri ilave edip sebzeler yumuşayana kadar 15 dakika daha pişirin."
      ),
      chefTip = "Patatesleri etler yumuşadıktan sonra eklerseniz dağılmadan diri kalır.",
      aiChefInsight = "Yanında tane tane tereyağlı pirinç pilavı ile tam bir ziyafettir."
    ),

    // 62
    Recipe(
      id = "testi_kebabi",
      title = "Kapadokya Usulü Testi Kebabı",
      description = "Kuzu eti, arpacık soğan, sarımsak, biber ve domateslerin kendi suyunda ağır ağır pişmesi.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 55,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 430,
      tags = listOf("Geleneksel", "Et Yemeği", "Kebap"),
      wikiTitle = "Testi_kebabı",
      enWikiTitle = "Testi_kebab",
      imageSearchQuery = "Testi kebabi pottery kebab Cappadocia",
      emoji = "🏺",
      ingredients = listOf(
        RecipeIngredient("kuzu_kusbasi", "Kuzu Kuşbaşı", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("domates", "Domates", "3 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("arpack_sogan", "Arpacık Soğan", "8 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "5 diş bütün", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kekik", "Kekik & Karabiber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kuzu eti, arpacık soğan, sarımsak, biber ve domatesleri çiğden baharatlarla harmanlayın.",
        "Toprak güvece veya fırın poşetine alıp üzerine tereyağı parçaları yerleştirin ve ağzını sıkıca kapatın.",
        "180 derece fırında kendi buharında yaklaşık 55 dakika lokum gibi pişirin."
      ),
      chefTip = "Hiç su eklemeden sebzelerin kendi suyuyla pişmesi kebabın asıl sırrıdır.",
      aiChefInsight = "Toprak testi yoksa kapaklı döküm tencere veya güveç kabı aynı etkiyi verir."
    ),

    // 63
    Recipe(
      id = "kuzu_tandir",
      title = "Fırında Lokum Kuzu Tandır",
      description = "Biberiye, taze kekik ve sarımsak aromalı, kemikten sıyrılan yumuşacık kuzu kol tandır.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 90,
      difficulty = "Orta",
      defaultServings = 5,
      caloriesPerServing = 510,
      tags = listOf("Geleneksel", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Kuzu_tandır",
      enWikiTitle = "Tandır_kebab",
      imageSearchQuery = "Kuzu tandir Turkish roasted lamb",
      emoji = "🍖",
      ingredients = listOf(
        RecipeIngredient("kuzu_kol", "Kuzu Kol / Kemikli Et", "1 kg", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("arpack_sogan", "Arpacık Soğan", "8 adet", true, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "6 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("taze_kekik", "Taze Kekik", "4 dal", false, IngredientCategory.SEBZE),
        RecipeIngredient("biberiye", "Taze Biberiye", "2 dal", true, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tuz", "Kaya Tuzu", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kuzu etini tereyağı, tuz, sarımsak ve taze otlarla ovup döküm tavada dışını mühürleyin.",
        "Yağlı kağıt ve folyo ile sıkıca sararak 170 derece fırında 1.5 saat ağır ağır pişirin.",
        "Son 10 dakikada üzerini açıp nar gibi kızarmasını sağlayın."
      ),
      chefTip = "Fırından çıkardıktan sonra kesmeden 10 dakika dinlendirirseniz et suyunu salmaz.",
      aiChefInsight = "Altında çıkan et suyunu iç pilav yapımında kullanabilirsiniz."
    ),

    // 64
    Recipe(
      id = "beyti_sarma",
      title = "Yoğurtlu Soslu Beyti Sarma",
      description = "Yufkaya sarılı baharatlı kebap köfteleri; üzerinde tereyağlı domates sosu ve sarımsaklı süzme yoğurt.",
      prepTimeMinutes = 25,
      cookTimeMinutes = 25,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 495,
      tags = listOf("Kebap", "Et Yemeği", "Fırın"),
      wikiTitle = "Beyti_kebabı",
      enWikiTitle = "Beyti_kebab",
      imageSearchQuery = "Beyti kebab Turkish yogurt tomato sauce",
      emoji = "🌯",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "400 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("yufka", "Taze Yufka / Lavaş", "2 adet", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kıyma, sarımsak, maydanoz ve baharatları yoğurup uzun rulolar halinde fırında 15 dakika pişirin.",
        "Pişen etleri yufkaya sıkıca sarıp verev dilimleyin ve tekrar fırında 10 dakika kızartın.",
        "Üzerine tereyağlı domates sosu ve süzme yoğurt gezdirerek servis edin."
      ),
      chefTip = "Yufkanın üzerine eritilmiş tereyağı sürmek çıtır olmasını sağlar.",
      aiChefInsight = "İnce lavaş ekmeği ile de pratik şekilde sarılabilir."
    ),

    // 65
    Recipe(
      id = "patlican_kebabi",
      title = "Fırında Gaziantep Patlıcan Kebabı",
      description = "Kalın halka patlıcan dilimleri arasına dizilen kuzu köfteleri, domates ve biberlerin fırında közlenmesi.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 40,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 390,
      tags = listOf("Geleneksel", "Kebap", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Patlıcan_kebabı",
      enWikiTitle = "Eggplant_kebab",
      imageSearchQuery = "Patlican kebabi Turkish eggplant kebab",
      emoji = "🍆",
      ingredients = listOf(
        RecipeIngredient("patlican", "Kemer Patlıcan", "4 adet kalın doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("kuzu_kiyma", "Kuzu / Dana Kıyma", "400 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("biber", "Yeşil Biber", "4 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("karabiber", "Karabiber", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kıymayı sadece tuz ve karabiberle yoğurup ceviz büyüklüğünde parçalar yapın.",
        "Tepsiye bir patlıcan bir köfte olacak şekilde sıkıca dizin, ortasına domates, biber ve sarımsak koyun.",
        "210 derece fırında patlıcanlar közlenene kadar 40 dakika pişirin."
      ),
      chefTip = "Patlıcanların kabuklarını soymadan 3 cm kalınlığında doğrayın ki dağılmasın.",
      aiChefInsight = "Pişince üzerine temiz bir tepsi kapatıp 5 dakika terletmek kabuğunu yumuşatır."
    ),

    // 66
    Recipe(
      id = "arnavut_cigeri",
      title = "Lokum Gibi Arnavut Ciğeri",
      description = "Zarına ayıklanmış küp ciğerlerin unlanıp kızartılması; yanında sumaklı kırmızı soğan ve patates küpleri.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 10,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 385,
      tags = listOf("Hızlı", "Geleneksel", "Et Yemeği"),
      wikiTitle = "Arnavut_ciğeri",
      enWikiTitle = "Arnavut_ciğeri",
      imageSearchQuery = "Arnavut cigeri Turkish fried liver",
      emoji = "🥩",
      ingredients = listOf(
        RecipeIngredient("kuzu_ciger", "Kuzu Ciğer", "500 gram küp doğranmış", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("un", "Un", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("patates", "Patates", "2 adet küp kızartmalık", false, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_sogan", "Kırmızı Soğan", "1 adet piyazlık", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sumak", "Sumak", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("toz_kirmizi_biber", "Toz Kırmızı Biber", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Ciğerleri kesinlikle yıkamadan süzgeçte bekletin, un ve tuz karışımına bulayıp fazla ununu silkeleyin.",
        "Kızgın yağda en fazla 2-3 dakika pişirip çıkarın (fazla pişerse sertleşir).",
        "Kızarmış patates küpleri, toz biber ve sumaklı maydanozlu soğanla harmanlayıp sunun."
      ),
      chefTip = "Ciğer kızartılırken yağ çok kızgın olmalı ve kısa sürede çıkarılmalıdır.",
      aiChefInsight = "Unun içine yarım çay kaşığı karbonat eklemek dışını ekstra çıtır yapar."
    ),

    // 67
    Recipe(
      id = "tantuni",
      title = "Mersin Usulü Et Tantuni",
      description = "Minik doğranmış pamuk gibi dana bonfile, toz kırmızı biberli saç yağı, sumaklı soğan ve lavaş.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 420,
      tags = listOf("Hızlı", "Et Yemeği", "Sokak Lezzeti"),
      wikiTitle = "Tantuni",
      enWikiTitle = "Tantuni",
      imageSearchQuery = "Tantuni Mersin Turkish wrap",
      emoji = "🌯",
      ingredients = listOf(
        RecipeIngredient("dana_bonfile", "Dana Bonfile", "400 gram minik kuşbaşı", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pide_ekmegi", "Lavaş Ekmeği", "4 adet", false, IngredientCategory.DIGER),
        RecipeIngredient("domates", "Domates", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet piyazlık", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sumak", "Sumak", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("toz_kirmizi_biber", "Toz Kırmızı Biber", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Minik doğranmış etleri önce az suda haşlayıp yumuşatın.",
        "Geniş tavada sıvı yağ ve toz kırmızı biberi kızdırın, etleri alıp ara ara az su serperek soteleyin.",
        "Lavaşları tavadaki biberli yağa bastırıp içine et, domates ve sumaklı soğan koyarak dürüm yapın."
      ),
      chefTip = "Etin suyunu kaybetmemesi için tavaya birkaç kaşık sıcak su gezdirmek Mersin sırrıdır.",
      aiChefInsight = "Tavuk göğsüyle hazırlayarak hafif tavuk tantuni de yapabilirsiniz."
    ),

    // 68
    Recipe(
      id = "sac_kavurma",
      title = "Kekikli Lokum Dana Sac Kavurma",
      description = "Yüksek ateşte mühürlenmiş dana kuşbaşı, kapya biber, yeşil biber, domates ve dağ kekiği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 415,
      tags = listOf("Et Yemeği", "Glutensiz", "Yüksek Protein"),
      wikiTitle = "Sac_kavurma",
      imageSearchQuery = "Sac kavurma Turkish meat saute",
      emoji = "🥘",
      ingredients = listOf(
        RecipeIngredient("kusbasi", "Dana Kuşbaşı", "500 gram küçük doğranmış", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_biber", "Kapya Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet kabuksuz", false, IngredientCategory.SEBZE),
        RecipeIngredient("kekik", "Dağ Kekiği", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Isınmış tavada veya sacda etleri suyunu çekene dek kavurun, ardından tereyağını ekleyin.",
        "Soğan ve biberleri ekleyip diriliğini kaybedene kadar soteleyin.",
        "Domates, tuz ve kekiği ekleyip 5 dakika daha pişirerek sıcak servis edin."
      ),
      chefTip = "Tuzu ve kekiği en son ekleyin ki et sertleşmesin ve kekik yanmasın.",
      aiChefInsight = "Lavaş ekmeği ve tereyağlı bulgur pilavıyla mükemmel bir ikili olur."
    ),

    // 69
    Recipe(
      id = "eksili_sulu_kofte",
      title = "Patatesli Terbiyeli Ekşili Sulu Köfte",
      description = "Pirinçli misket köfteler, küp patates ve havuçların yumurtalı limonlu terbiyeyle buluşması.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 330,
      tags = listOf("Geleneksel", "Et Yemeği", "Ekonomik"),
      wikiTitle = "Sulu_köfte",
      imageSearchQuery = "Eksili kofte Turkish meatball soup",
      emoji = "🍲",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "300 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pirinc", "Pirinç", "3 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("patates", "Patates", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("yumurta", "Yumurta Sarısı", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT)
      ),
      steps = listOf(
        "Kıyma, yıkanmış pirinç, tuz ve karabiberi yoğurup misket köfteler yuvarlayın ve hafifçe una bulayın.",
        "Kaynayan suda havuç ve patatesleri 5 dakika haşlayıp köfteleri ekleyin ve 15 dakika pişirin.",
        "Yumurta sarısı ve limon suyunu sıcak sudan alıp ılıklaştırarak tencereye dökün."
      ),
      chefTip = "Köfteleri unlu tepside sallamak hem dağılmalarını önler hem suya kıvam verir.",
      aiChefInsight = "Üzerine ince kıyılmış maydanoz serpiştirerek sunun."
    ),

    // 70
    Recipe(
      id = "hamsi_tava",
      title = "Karadeniz Usulü Çıtır Hamsi Tava",
      description = "Kılçıkları temizlenip mısır ununa bulanmış hamsilerin tavada nar gibi kızarmış geleneksel hali.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 340,
      tags = listOf("Balık", "Geleneksel", "Hızlı"),
      wikiTitle = "Hamsi_tava",
      enWikiTitle = "Anchovy",
      imageSearchQuery = "Hamsi tava fried anchovies Turkish",
      emoji = "🐟",
      ingredients = listOf(
        RecipeIngredient("hamsi", "Taze Hamsi", "750 gram ayıklanmış", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("misir_unu", "Mısır Unu", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "4 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "1 adet dilimlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("roka", "Roka", "1 demet", true, IngredientCategory.SEBZE),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Ayıklanıp kurulanmış hamsileri tuzlayın ve mısır ununa bulayın.",
        "Yağlanmış tavaya kuyrukları merkeze gelecek şekilde yelpaze gibi dizin.",
        "Orta ateşte alt yüzü kızarınca düz bir kapak yardımıyla ters çevirip diğer yüzünü pişirin."
      ),
      chefTip = "Tava kapağıyla çevirirken fazla yağı önce süzün, sonra tavaya geri koyun.",
      aiChefInsight = "Yanında kırmızı soğanlı roka salatası ve limon harika gider."
    ),

    // 71
    Recipe(
      id = "firinda_levrek",
      title = "Defne Yapraklı Fırında Levrek",
      description = "Patates ve soğan yatakları üzerinde zeytinyağı, sarımsak, limon ve defne yaprağıyla fırınlanan bütün levrek.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 350,
      tags = listOf("Balık", "Glutensiz", "Yüksek Protein"),
      wikiTitle = "Levrek",
      enWikiTitle = "European_seabass",
      imageSearchQuery = "Roasted sea bass lemon potatoes herbs",
      emoji = "🐟",
      ingredients = listOf(
        RecipeIngredient("levrek", "Temizlenmiş Levrek", "2 adet", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patates", "Patates", "2 adet ince halka", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet halka", false, IngredientCategory.SEBZE),
        RecipeIngredient("limon", "Limon", "1 adet dilimlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("defne_yapragi", "Defne Yaprağı", "4 yaprak", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Tepsiye ince doğranmış patates ve soğan halkalarını yerleştirip hafifçe yağlayın.",
        "Üzerine çizik attığınız levrekleri koyup karın boşluklarına limon, sarımsak ve defne yaprağı yerleştirin.",
        "200 derece fırında 30 dakika pişirin."
      ),
      chefTip = "Balığın kurumasını önlemek için pişirirken üzerine yağlı kağıt örtebilirsiniz.",
      aiChefInsight = "Kişniş veya taze kekik ekleyerek Akdeniz aroması katabilirsiniz."
    ),

    // 72
    Recipe(
      id = "izgara_cipura",
      title = "Zeytinyağlı Kekikli Çipura Izgara",
      description = "Sarımsak, limon ve taze kekikle marine edilmiş dışı çıtır içi sulu çipura ızgara.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 330,
      tags = listOf("Balık", "Glutensiz", "Hızlı"),
      enWikiTitle = "Gilt-head_bream",
      imageSearchQuery = "Grilled sea bream fish herbs lemon",
      emoji = "🐠",
      ingredients = listOf(
        RecipeIngredient("cipura", "Temizlenmiş Çipura", "2 adet", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("taze_kekik", "Taze Kekik", "3 dal", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("roka", "Roka", "1 demet", true, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_sogan", "Kırmızı Soğan", "1 adet", true, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Zeytinyağı, limon suyu, ezilmiş sarımsak ve tuzu çırpıp balıkların her yerine sürün.",
        "İçine taze kekik yerleştirip döküm ızgarada veya fırının ızgara ayarında iki tarafını kızartın.",
        "Roka ve kırmızı soğan eşliğinde servis edin."
      ),
      chefTip = "Izgaraya yapışmaması için ızgarayı iyice ısıtıp fırça ile yağlayın.",
      aiChefInsight = "Yanında tahinli tarator veya fırın patates çok yakışır."
    ),

    // 73
    Recipe(
      id = "kalamar_tava",
      title = "Çıtır Kalamar Tava & Tarator Sos",
      description = "Maden suyu ve karbonatla yumuşatılmış altın sarısı çıtır kalamar halkaları; cevizli tarator sos ile.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 5,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 365,
      tags = listOf("Balık", "Meze", "Hızlı"),
      wikiTitle = "Kalamar_tava",
      enWikiTitle = "Fried_calamari",
      imageSearchQuery = "Fried calamari rings lemon",
      emoji = "🦑",
      ingredients = listOf(
        RecipeIngredient("kalamar", "Halka Kalamar", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("maden_suyu", "Sade Maden Suyu", "1 şişe", false, IngredientCategory.DIGER),
        RecipeIngredient("karbonat", "Karbonat", "1 çay kaşığı", false, IngredientCategory.DIGER),
        RecipeIngredient("un", "Un", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 çay bardağı tarator için", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("galeta_unu", "Galeta Unu", "3 yemek kaşığı tarator için", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Kalamar halkalarını karbonat, şeker, limon suyu ve maden suyu karışımında 1 saat bekletip ovun.",
        "Süzülen kalamarları una bulayıp kızgın derin yağda tam 3 dakika kızartın.",
        "Yoğurt, ceviz, galeta unu ve sarımsağı karıştırıp tarator sosu hazırlayın."
      ),
      chefTip = "Kalamarı 3-4 dakikadan uzun kızartırsanız lastik gibi sertleşir.",
      aiChefInsight = "Maden suyu marine işlemi kalamarın pamuk gibi yumuşak olmasını sağlar."
    ),

    // 74
    Recipe(
      id = "tereyagli_karides",
      title = "Güveçte Kaşarlı Tereyağlı Karides",
      description = "Köpüren tereyağında sarımsak, çeri domates ve acı süs biberiyle pişen nefis karides güveç.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 320,
      tags = listOf("Hızlı", "Balık", "Meze", "Glutensiz"),
      wikiTitle = "Karides_güveç",
      imageSearchQuery = "Garlic butter shrimp casserole guvec",
      emoji = "🦐",
      ingredients = listOf(
        RecipeIngredient("karides", "Ayıklanmış Karides", "350 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "4 diş dilimlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("cherry_domates", "Çeri Domates", "8 adet ortadan kesilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("aci_biber", "Acı Süs Biberi", "2 adet", true, IngredientCategory.SEBZE),
        RecipeIngredient("kasar", "Rende Kaşar", "1 çay bardağı", true, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Güveçte tereyağını eritip sarımsakları ve doğranmış biberleri hafifçe çevirin.",
        "Domatesleri ve karidesleri ekleyip 6-7 dakika yüksek ısıda pişirin.",
        "Üzerine kaşar serpip fırının ızgara ayarında eriyene kadar bekletin."
      ),
      chefTip = "Karidesi fazla pişirmemek suyunun içinde kalması için önemlidir.",
      aiChefInsight = "Suyuna ekmek banarak yemek keyfini ikiye katlar."
    ),

    // 75
    Recipe(
      id = "kori_soslu_tavuk",
      title = "Mantarlı Köri Soslu Tavuk",
      description = "Altın sarısı köri baharatı, krema ve mantarla sotelenmiş lokum gibi tavuk göğsü.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 390,
      tags = listOf("Hızlı", "Yüksek Protein", "Glutensiz"),
      enWikiTitle = "Chicken_curry",
      imageSearchQuery = "Creamy curry chicken mushroom",
      emoji = "🍛",
      ingredients = listOf(
        RecipeIngredient("tavuk_gogsu", "Tavuk Göğsü", "450 gram küp", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("krema", "Sıvı Krema", "1 paket", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kori", "Köri Baharatı", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("mantar", "Kültür Mantarı", "200 gram", true, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Tereyağında tavuk parçalarını mühürleyin, doğranmış mantarları ve sarımsağı ekleyip soteleyin.",
        "Köriyi tavaya ekleyip kokusu çıkana kadar 1 dakika çevirin.",
        "Kremayı döküp sos koyulaşana dek 5 dakika kısık ateşte pişirin."
      ),
      chefTip = "Köriyi kremadan önce yağda hafif kavurmak aromasını ortaya çıkarır.",
      aiChefInsight = "Yanında sade basmati veya makarna ile servis edebilirsiniz."
    )
  )
}
