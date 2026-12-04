package com.example.data

object RecipeDatabasePart4 {
  val list = listOf(
    // 76
    Recipe(
      id = "lahmacun",
      title = "Çıtır Ev Usulü Taş Fırın Lahmacun",
      description = "İncecik açılmış hamur üzerinde domates, kapya biber, maydanoz ve baharatlı kıyma harcı.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 12,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 340,
      tags = listOf("Hamur İşi", "Et Yemeği", "Geleneksel"),
      wikiTitle = "Lahmacun",
      enWikiTitle = "Lahmacun",
      imageSearchQuery = "Lahmacun Turkish pizza parsley lemon",
      emoji = "🫓",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "3.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_maya", "İnstant Maya", "Yarım paket", true, IngredientCategory.DIGER),
        RecipeIngredient("kiyma", "Orta Yağlı Dana Kıyma", "300 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("domates", "Domates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_biber", "Kapya Biber", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "1 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Un, su ve tuzla (isteğe bağlı az mayayla) yumuşak bir hamur yoğurup bezeler ayırın.",
        "Sebzeleri rondodan geçirip kıyma, salça ve baharatlarla sürülebilir kıvama getirin.",
        "Hamurları incecik açıp harcı yayın, en yüksek ısıdaki fırında veya kapaklı tavada 6-8 dakika pişirin."
      ),
      chefTip = "Fırının tabanına önceden ısıtılmış ters çevrilmiş tepsi koymak taş fırın etkisi verir.",
      aiChefInsight = "Bol maydanoz, sumaklı soğan ve sıkılmış limonla dürüm yaparak sunun."
    ),

    // 77
    Recipe(
      id = "kiymali_pide",
      title = "Fırında Kıymalı Kaşarlı Pide",
      description = "Kenarları kıvrılmış yumuşacık mayalı hamur içinde domatesli, biberli kavrulmamış kıyma ve kaşar.",
      prepTimeMinutes = 35,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 445,
      tags = listOf("Hamur İşi", "Et Yemeği", "Fırın"),
      wikiTitle = "Kıymalı_pide",
      enWikiTitle = "Pide_(Turkish_flatbread)",
      imageSearchQuery = "Kiymali pide Turkish flatbread",
      emoji = "🥖",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "4 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_maya", "Kuru Maya", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("kiyma", "Dana Kıyma", "350 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("kasar", "Rende Kaşar", "150 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates", "Domates", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Un, maya, ılık su ve tuzla yumuşak hamur yoğurup 30 dakika mayalandırın.",
        "Kıyma, ince doğranmış soğan, biber, domates ve baharatları çiğden karıştırıp bezelerin içine yayın.",
        "Kenarlarını katlayıp 230 derece fırında 15 dakika pişirin, çıkınca kenarlarına tereyağı sürüp kaşar serpin."
      ),
      chefTip = "Fırından çıkar çıkmaz kenarlarına tereyağı sürmek yumuşak ve parlak görünüm kazandırır.",
      aiChefInsight = "Sadece kuşbaşı et veya sucukla da farklı çeşitlerini yapabilirsiniz."
    ),

    // 78
    Recipe(
      id = "karadeniz_pidesi",
      title = "Yumurtalı Karadeniz Peynirli Pidesi",
      description = "Bol tereyağlı, eriyen kolot ve kaşar peynirli, ortasında tam kıvamında yumurtasıyla Trabzon klasiği.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 460,
      tags = listOf("Hamur İşi", "Vejetaryen", "Fırın", "Kahvaltı"),
      wikiTitle = "Karadeniz_pidesi",
      imageSearchQuery = "Karadeniz pidesi Turkish egg cheese pide",
      emoji = "🍳",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "3.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_maya", "Kuru Maya", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("kolot_peyniri", "Kolot Peyniri", "200 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kasar", "Kaşar Peyniri", "100 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yumurta", "Yumurta", "2 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Köy Tereyağı", "2.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Mayalı hamuru ince uzun sandal şeklinde açıp kenarlarını içe doğru kıvırın.",
        "İçine kolot ve kaşar peyniri karışımını doldurup 220 derecede kenarları kızarana dek pişirin.",
        "Fırından almaya 3 dakika kala ortasına yumurta kırıp tereyağı parçaları ekleyin."
      ),
      chefTip = "Peyniri bol kullanıp sıcakken tereyağıyla karıştırmak uzayan kıvamı verir.",
      aiChefInsight = "Kolot peyniri bulamazsanız kaşar ve dil peyniri karışımı kullanabilirsiniz."
    ),

    // 79
    Recipe(
      id = "su_boregi",
      title = "Gerçek El Açması Peynirli Su Böreği",
      description = "Haşlanmış ince hamur katları arasında bol tereyağı, beyaz peynir ve maydanozlu saray lezzeti.",
      prepTimeMinutes = 45,
      cookTimeMinutes = 40,
      difficulty = "Zor",
      defaultServings = 8,
      caloriesPerServing = 385,
      tags = listOf("Börek", "Geleneksel", "Vejetaryen", "Hamur İşi"),
      wikiTitle = "Su_böreği",
      enWikiTitle = "Su_böreği",
      imageSearchQuery = "Su boregi Turkish cheese borek",
      emoji = "🥧",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta", "5 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "350 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "150 gram eritilmiş", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("maydanoz", "Maydanoz", "1 demet ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("tuz", "Tuz", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Yumurta, tuz ve unla pürüzsüz bir hamur yoğurup 10 bezeye ayırın ve incecik açın.",
        "İlk ve son kat hariç tüm yufkaları kaynar tuzlu suda 30 saniye haşlayıp soğuk suya çıkarın.",
        "Aralarına tereyağı sürüp orta kata peynirli maydanozlu harcı yayın ve fırında nar gibi kızartın."
      ),
      chefTip = "Haşlanan yufkaları soğuk sudan geçirip temiz bez üzerinde fazla suyunu almak yırtılmayı önler.",
      aiChefInsight = "Peynirin içine biraz kaşar veya lor karıştırarak lezzeti dengeleyebilirsiniz."
    ),

    // 80
    Recipe(
      id = "ispanakli_gul_boregi",
      title = "Çıtır Ispanaklı Peynirli Gül Böreği",
      description = "Sütlü yoğurtlu sosla ıslatılmış yufkaların içine ıspanaklı peynirli harç sarılarak yapılan çıtır börek.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 6,
      caloriesPerServing = 310,
      tags = listOf("Börek", "Vejetaryen", "Fırın"),
      wikiTitle = "Gül_böreği",
      imageSearchQuery = "Gul boregi Turkish spiral pastry spinach",
      emoji = "🌀",
      ingredients = listOf(
        RecipeIngredient("yufka", "Taze Yufka", "3 adet", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("ispanak", "Taze Ispanak", "400 gram doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "150 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("yumurta", "Yumurta", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yogurt", "Yoğurt", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Soğanı kavurup doğranmış ıspanakları ekleyin ve suyunu çekince ocaktan alıp peynirle karıştırın.",
        "Üçgen kesilmiş yufkaları yoğurtlu sıvı yağlı sosla ıslatıp geniş kenarına harç koyun ve rulo sarıp gül şekli verin.",
        "Üzerine yumurta sarısı sürüp 190 derece fırında 30 dakika kızartın."
      ),
      chefTip = "Ispanak harcını soğuttuktan sonra peynir eklerseniz peynir eriyip hamuru ıslatmaz.",
      aiChefInsight = "Üzerine çörek otu ve susam serpiştirmek görünümünü güzelleştirir."
    ),

    // 81
    Recipe(
      id = "gozleme",
      title = "Tavada El Açması Peynirli Gözleme",
      description = "İncecik açılan hamurun arasına lor ve beyaz peynirli maydanoz konularak sacda veya tavada pişirilmesi.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 320,
      tags = listOf("Kahvaltı", "Hamur İşi", "Ekonomik", "Vejetaryen"),
      wikiTitle = "Gözleme",
      enWikiTitle = "Gözleme",
      imageSearchQuery = "Gozleme Turkish flatbread",
      emoji = "🫓",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "3 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "150 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("lor_peyniri", "Lor Peyniri", "100 gram", true, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Un, tuz ve ılık suyla ele yapışmayan orta yumuşaklıkta hamur yoğurup 15 dakika dinlendirin.",
        "Bezeleri incecik açıp yarısına peynirli maydanozlu harçtan koyun ve D şeklinde kapatın.",
        "Isınmış yapışmaz tavada her iki yüzünü beneklenene kadar pişirip sıcakken tereyağı sürün."
      ),
      chefTip = "Hamuru açtıktan sonra çok kalın bırakmazsanız çıtır ve katmanlı pişer.",
      aiChefInsight = "Haşlanmış baharatlı patates veya ıspanaklı iç harçla da çeşitlendirebilirsiniz."
    ),

    // 82
    Recipe(
      id = "pisi",
      title = "Yağ Çekmeyen Puf Kahvaltılık Pişi",
      description = "Maya ve yoğurtla kabaran pamuk gibi hamurun kızgın yağda balon gibi şişen kahvaltı efsanesi.",
      prepTimeMinutes = 35,
      cookTimeMinutes = 12,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 290,
      tags = listOf("Kahvaltı", "Hamur İşi", "Ekonomik"),
      wikiTitle = "Pişi",
      enWikiTitle = "Boortsog",
      imageSearchQuery = "Turkish pisi fried dough",
      emoji = "🥯",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "3.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_maya", "Kuru Maya", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("yogurt", "Yoğurt", "2 yemek kaşığı", true, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sivi_yag", "Kızartma Yağı", "1.5 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Un, maya, yoğurt, tuz ve ılık suyla yumuşak hamur yoğurup 30 dakika mayalandırın.",
        "Hamuru merdaneyle yarım parmak kalınlığında açıp bardak veya bıçakla kesin.",
        "Kızgın derin yağda iki tarafını altın sarısı olana dek hızlıca kızartın."
      ),
      chefTip = "Yağın yeterince kızgın olması hamurun yağ çekmeden kabarmasını sağlar.",
      aiChefInsight = "Yanında ezine beyaz peynir, siyah zeytin ve domatesle nefis gider."
    ),

    // 83
    Recipe(
      id = "mihlama",
      title = "Uzayan Karadeniz Mıhlaması (Kuymak)",
      description = "Köy tereyağında kavrulmuş mısır unu ve uzadıkça uzayan hakiki Trabzon kolot peyniri.",
      prepTimeMinutes = 5,
      cookTimeMinutes = 12,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 370,
      tags = listOf("Hızlı", "Kahvaltı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "Kuymak",
      enWikiTitle = "Kuymak",
      imageSearchQuery = "Kuymak Mihlama Turkish cheese cornmeal",
      emoji = "🧀",
      ingredients = listOf(
        RecipeIngredient("misir_unu", "Mısır Unu", "3 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kolot_peyniri", "Kolot / Tel Peynir", "200 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Köy Tereyağı", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tuz", "Tuz", "Yarım çay kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Bakır veya kalın tabanlı tavada tereyağını eritip mısır ununu rengi hafif dönene kadar kavurun.",
        "1.5 su bardağı sıcak suyu yavaşça ekleyip koyulaşana dek karıştırın.",
        "Peynirleri ilave edip kısık ateşte peynir eriyip yağını yüzeye çıkarana kadar pişirin."
      ),
      chefTip = "Peyniri ekledikten sonra sürekli karıştırmak yerine kendi halinde eriyip yağ salmasını bekleyin.",
      aiChefInsight = "Kolot yoksa kaşar ve dil peynirini yarı yarıya karıştırarak aynı uzamayı alabilirsiniz."
    ),

    // 84
    Recipe(
      id = "kabak_mucver",
      title = "Dereotlu Fırın veya Tava Kabak Mücver",
      description = "Rendelenmiş taze kabak, dereotu, taze soğan, beyaz peynir ve yumurtayla yapılan hafif sebze köftesi.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 195,
      tags = listOf("Vejetaryen", "Ekonomik", "Hızlı", "Meze"),
      wikiTitle = "Mücver",
      enWikiTitle = "Mücver",
      imageSearchQuery = "Zucchini fritters mucver Turkish",
      emoji = "🥒",
      ingredients = listOf(
        RecipeIngredient("kabak", "Kabak", "3 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("yumurta", "Yumurta", "2 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "4 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("dereotu", "Dereotu", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("taze_sogan", "Taze Soğan", "3 dal", false, IngredientCategory.SEBZE),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "100 gram ufalanmış", true, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Rendelenmiş kabakların suyunu avucunuzla iyice sıkıp derin bir kaba alın.",
        "Yumurta, un, ince kıyılmış dereotu, taze soğan, peynir ve baharatları ekleyip karıştırın.",
        "Kaşıkla kızgın tavaya döküp iki yüzünü altın sarısı kızartın veya 190 derecede fırınlayın."
      ),
      chefTip = "Kabakların suyunu ne kadar iyi sıkarsanız o kadar az un ister ve çıtır olur.",
      aiChefInsight = "Sarımsaklı süzme yoğurtla soğuk veya ılık harika bir mezedir."
    ),

    // 85
    Recipe(
      id = "dereotlu_pogaca",
      title = "Kıyır Kıyır Dereotlu Peynirli Poğaça",
      description = "Mayasız, kabartma tozlu ve bol dereotlu; 15 dakikada hazırlanan pastane tadında ev poğaçası.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 6,
      caloriesPerServing = 275,
      tags = listOf("Kahvaltı", "Hamur İşi", "Hızlı", "Vejetaryen"),
      wikiTitle = "Poğaça",
      enWikiTitle = "Pogača",
      imageSearchQuery = "Turkish dill cheese pogaca pastry",
      emoji = "🥐",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "3.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yogurt", "Yoğurt", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "100 gram oda sıcaklığında", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yumurta", "Yumurta", "2 adet (1 sarısı üzerine)", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kabartma_tozu", "Kabartma Tozu", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "150 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("dereotu", "Dereotu", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("corek_otu", "Çörek Otu", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Oda sıcaklığındaki tereyağı, yoğurt, yumurta, un, kabartma tozu ve kıyılmış dereotunu yoğurun.",
        "Hamurdan parçalar koparıp içine beyaz peynir koyarak yuvarlayın.",
        "Üzerine yumurta sarısı ve çörek otu serpip 180 derece fırında 25 dakika pişirin."
      ),
      chefTip = "Hamura 1 yemek kaşığı sirke katmak poğaçaların günlerce kıyır kalmasını sağlar.",
      aiChefInsight = "Sıcak çayın yanında kahvaltıda veya beş çayında mükemmeldir."
    ),

    // 86
    Recipe(
      id = "fava",
      title = "Ege Usulü Zeytinyağlı Bakla Fava",
      description = "Kuru iç baklanın soğan, zeytinyağı ve limonla pürüzsüz ezilmesi; dereotu ve sızma zeytinyağı ile.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 190,
      tags = listOf("Meze", "Zeytinyağlı", "Vegan", "Glutensiz"),
      wikiTitle = "Fava",
      enWikiTitle = "Fava_(Greek_dish)",
      imageSearchQuery = "Turkish fava broad bean puree dill",
      emoji = "🌿",
      ingredients = listOf(
        RecipeIngredient("kuru_bakla", "Kuru İç Bakla", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet iri", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("seker", "Toz Şeker", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("dereotu", "Taze Dereotu", "Yarım demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Islatılmış bakla, doğranmış soğan, şeker, tuz ve zeytinyağının yarısını sıcak suyla yumuşayana dek pişirin.",
        "Limon suyunu ekleyip pürüzsüz olana kadar blenderdan geçirin ve ıslatılmış kalıba döküp soğutun.",
        "Dilimleyip üzerine dereotu ve kalan zeytinyağını gezdirin."
      ),
      chefTip = "Buzdolabında en az 3 saat dinlendirirseniz kalıp gibi kesilir.",
      aiChefInsight = "İnce kıyılmış kırmızı soğan dilimleriyle sunumu tamamlayabilirsiniz."
    ),

    // 87
    Recipe(
      id = "acili_ezme",
      title = "Zırh Tadında Gaziantep Acılı Ezme",
      description = "İncecik kıyılmış domates, kapya biber, soğan, biber salçası, sumak ve hakiki nar ekşisi.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 0,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 110,
      tags = listOf("Meze", "Vegan", "Hızlı", "Glutensiz"),
      wikiTitle = "Acılı_ezme",
      imageSearchQuery = "Acili ezme Turkish spicy tomato salad",
      emoji = "🌶️",
      ingredients = listOf(
        RecipeIngredient("domates", "Olgun Domates", "3 adet kabuksuz", false, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_biber", "Kapya Biber", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Sivri Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet küçük", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nar_eksisi", "Nar Ekşisi", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("sumak", "Sumak & Pul Biber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Domates, biber, soğan ve maydanozu bıçakla mümkün olduğunca minik doğrayın ve fazla suyunu süzün.",
        "Biber salçası, nar ekşisi, zeytinyağı, sumak ve pul biberle harmanlayıp tabağa yayın."
      ),
      chefTip = "Rondo yerine keskin bir bıçakla kıymak sulanmasını ve köpürmesini önler.",
      aiChefInsight = "Kebap ve ızgara yemeklerinin yanında iştah açıcı eşlikçidir."
    ),

    // 88
    Recipe(
      id = "muhammara",
      title = "Cevizli Biber Salçalı Muhammara",
      description = "Gaziantep biber salçası, kavrulmuş ceviz içi, sarımsak, nar ekşisi ve kimyonun nefis ezmesi.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 0,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 230,
      tags = listOf("Meze", "Vegan", "Kahvaltı", "Hızlı"),
      wikiTitle = "Muhammara",
      enWikiTitle = "Muhammara",
      imageSearchQuery = "Muhammara walnut red pepper dip",
      emoji = "🥜",
      ingredients = listOf(
        RecipeIngredient("biber_salcasi", "Tatlı / Acı Biber Salçası", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("galeta_unu", "Galeta Unu / Ekmek İçi", "Yarım su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("kimyon", "Kimyon", "1 çay kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nar_eksisi", "Nar Ekşisi", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Ceviz içini ve sarımsağı rondoda iri taneli kalacak şekilde çekin.",
        "Biber salçası, galeta unu, nar ekşisi, kimyon ve zeytinyağını ekleyip sürülebilir kıvama getirin."
      ),
      chefTip = "Cevizleri önceden kuru tavada 2 dakika kavurmak kokusunu artırır.",
      aiChefInsight = "Kahvaltıda kızarmış ekmek üzerine veya akşam mezesi olarak servis edilir."
    ),

    // 89
    Recipe(
      id = "havuc_tarator",
      title = "Cevizli Süzme Yoğurtlu Havuç Tarator",
      description = "Zeytinyağında yumuşayana kadar sotelenmiş tatlı havuçların sarımsaklı süzme yoğurtla buluşması.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 10,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 165,
      tags = listOf("Meze", "Vejetaryen", "Hızlı", "Glutensiz"),
      imageSearchQuery = "Carrot yogurt dip havuc tarator",
      emoji = "🥕",
      ingredients = listOf(
        RecipeIngredient("havuc", "Havuç", "4 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 avuç iri kıyılmış", true, IngredientCategory.BAKLIYAT),
        RecipeIngredient("mayonez", "Mayonez", "1 yemek kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Rendelenmiş havuçları zeytinyağında yumuşayıp rengini verene dek yaklaşık 7 dakika soteleyin ve soğutun.",
        "Süzme yoğurt, sarımsak, tuz ve isteğe bağlı 1 kaşık mayonezi çırpıp soğuyan havuçlarla karıştırın.",
        "Üzerine ceviz içi serperek servis yapın."
      ),
      chefTip = "Havuçlar tamamen soğumadan yoğurtla karıştırırsanız yoğurt sulanabilir.",
      aiChefInsight = "İçine dereotu da doğrayarak renk katabilirsiniz."
    ),

    // 90
    Recipe(
      id = "humus",
      title = "Tahinli Pastırmalı Sıcak Humus",
      description = "Kabukları soyulmuş haşlanmış nohut, tahin, limon ve sarımsak püresi; üzerinde tereyağlı pastırma.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 10,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 290,
      tags = listOf("Meze", "Geleneksel", "Glutensiz"),
      wikiTitle = "Humus_(yemek)",
      enWikiTitle = "Hummus",
      imageSearchQuery = "Turkish hummus tahini olive oil",
      emoji = "🧆",
      ingredients = listOf(
        RecipeIngredient("nohut", "Haşlanmış Nohut", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tahin", "Tahin", "4 yemek kaşığı", false, IngredientCategory.DIGER),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("kimyon", "Kimyon", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pastirma", "Pastırma", "50 gram", true, IngredientCategory.ET_TAVUK)
      ),
      steps = listOf(
        "Haşlanmış nohutların kabuklarını soyup tahin, limon suyu, sarımsak, kimyon ve az suyla rondodan geçirin.",
        "Kremamsı püreyi güveç veya tabağa yayın.",
        "Üzerine tereyağında çevrilmiş pastırma veya zeytinyağlı toz biber gezdirip servis edin."
      ),
      chefTip = "Nohutun kabuklarını soymak ve 1-2 küp buz eklemek ipeksi pürüzsüzlük sağlar.",
      aiChefInsight = "Pastırma eklemeden vegan meze olarak da sunulabilir."
    ),

    // 91
    Recipe(
      id = "icli_kofte",
      title = "Çıtır Cevizli Antep İçli Köftesi",
      description = "İncecik bulgur hamuru içinde cevizli, baharatlı kavrulmuş kıyma harcı; kızartma veya haşlama.",
      prepTimeMinutes = 50,
      cookTimeMinutes = 15,
      difficulty = "Zor",
      defaultServings = 5,
      caloriesPerServing = 395,
      tags = listOf("Geleneksel", "Et Yemeği", "Meze"),
      wikiTitle = "İçli_köfte",
      enWikiTitle = "Kibbeh",
      imageSearchQuery = "Icli kofte Turkish stuffed bulgur",
      emoji = "🥟",
      ingredients = listOf(
        RecipeIngredient("ince_bulgur", "Köftelik İnce Bulgur", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("irmik", "İrmik", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kiyma", "Dana Kıyma", "350 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "3 adet ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("kimyon", "Kimyon & Karabiber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kıyma, bol soğan, salça, baharat ve cevizi kavurup buzdolabında tamamen dondurarak katılaştırın.",
        "Sıcak suyla ıslatılmış ince bulgur ve irmiği salçayla 15 dakika yoğurup macun kıvamına getirin.",
        "Elinizi ıslatarak hamuru incecik oyun, iç harçtan koyup limon şeklinde kapatın ve kızgın yağda kızartın."
      ),
      chefTip = "İç harcı buzdolabında dondurmak şekil verirken yağın hamuru yumuşatmasını engeller.",
      aiChefInsight = "Kızartmak istemezseniz limonlu tuzlu suda haşlayarak daha hafif hazırlayabilirsiniz."
    ),

    // 92
    Recipe(
      id = "etsiz_cig_kofte",
      title = "Urfa İsotlu Etsiz Çiğ Köfte",
      description = "Siyah Urfa isotu, ince bulgur, salça, nar ekşisi ve zeytinyağının yoğrulduğu sevilen lezzet.",
      prepTimeMinutes = 35,
      cookTimeMinutes = 0,
      difficulty = "Orta",
      defaultServings = 6,
      caloriesPerServing = 270,
      tags = listOf("Vegan", "Meze", "Geleneksel", "Ekonomik"),
      wikiTitle = "Çiğ_köfte",
      enWikiTitle = "Çiğ_köfte",
      imageSearchQuery = "Cig kofte Turkish bulgur lettuce lemon",
      emoji = "🌯",
      ingredients = listOf(
        RecipeIngredient("ince_bulgur", "Esmer / Köftelik İnce Bulgur", "3 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("isot", "Urfa İsot Biberi", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nar_eksisi", "Nar Ekşisi", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "Yarım su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("marul", "Göbek Marul", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("limon", "Limon", "2 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "İsotu az zeytinyağı ve sıcak suyla önceden ıslatıp renginin açılmasını sağlayın.",
        "Bulgur, salçalar, rendelenmiş soğan-sarımsak ve isotu buz veya soğuk su ilavesiyle 25 dakika yoğurun.",
        "Nar ekşisi ve zeytinyağını ekleyip sıkım yapın, marul ve limonla servis edin."
      ),
      chefTip = "Yoğururken buz kullanmak bulgurun hamurlaşmadan diri kalmasını sağlar.",
      aiChefInsight = "Lavaş arasına marul, turşu ve nar ekşisi ile dürüm yapabilirsiniz."
    ),

    // 93
    Recipe(
      id = "fistikli_baklava",
      title = "Gaziantep Usulü Fıstıklı Baklava",
      description = "Kıtır kıtır baklavalık yufka katları arasında bol yeşil Antep fıstığı ve mis kokulu sadeyağ.",
      prepTimeMinutes = 40,
      cookTimeMinutes = 45,
      difficulty = "Zor",
      defaultServings = 10,
      caloriesPerServing = 420,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "Baklava",
      enWikiTitle = "Baklava",
      imageSearchQuery = "Turkish pistachio baklava",
      emoji = "🍯",
      ingredients = listOf(
        RecipeIngredient("baklavalik_yufka", "Baklavalık Yufka", "1 paket (40 yaprak)", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("antep_fistigi", "Antep Fıstığı", "250 gram çekilmiş", false, IngredientCategory.DIGER),
        RecipeIngredient("sadeyag", "Sadeyağ / Tereyağı", "200 gram eritilmiş", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("seker", "Toz Şeker", "3 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "Yarım limon", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Şeker ve 3 bardak suyu 15 dakika kaynatıp limon ekleyerek şerbeti hazırlayın ve soğumaya bırakın.",
        "Tepsiye yufkaları aralarını yağlayarak serin, orta kata bol Antep fıstığı yayın.",
        "Dilimleyip kalan yağı dökün, 170 derecede 45 dakika kızartıp sıcak tatlıya ılık şerbet verin."
      ),
      chefTip = "Tereyağının üzerindeki köpüğü ve dibindeki süt tortusunu süzmek baklavanın kararmasını önler.",
      aiChefInsight = "Antep fıstığı yerine iri çekilmiş ceviz kullanarak da harika ev baklavası yapabilirsiniz."
    ),

    // 94
    Recipe(
      id = "hatay_kunefe",
      title = "Sıcak Uzayan Hatay Künefesi",
      description = "Tereyağlı tel kadayıf katları arasında tuzsuz künefe peyniri, sıcak şerbet, fıstık ve kaymak.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 450,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "Künefe",
      enWikiTitle = "Knafeh",
      imageSearchQuery = "Kunefe Turkish cheese pastry pistachio",
      emoji = "🧀",
      ingredients = listOf(
        RecipeIngredient("tel_kadayif", "Taze Tel Kadayıf", "300 gram didiklenmiş", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kunefe_peyniri", "Tuzsuz Künefe Peyniri", "250 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("seker", "Toz Şeker", "1.5 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("antep_fistigi", "Antep Fıstığı", "2 yemek kaşığı", true, IngredientCategory.DIGER),
        RecipeIngredient("kaymak", "Kaymak / Dondurma", "100 gram", true, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Şeker ve suyu kaynatıp şerbeti hazırlayın ve ılıtın. Kadayıfları eritilmiş tereyağıyla harmanlayın.",
        "Tavaya kadayıfın yarısını bastırın, ortasına peyniri yayıp kalan kadayıfla kapatıp iyice sıkıştırın.",
        "Ocakta veya fırında iki tarafını nar gibi kızartın, sıcakken şerbeti döküp fıstık ve kaymakla sunun."
      ),
      chefTip = "Tavayı pekmezle karıştırılmış tereyağı ile yağlamak künefeye muhteşem bir altın renk verir.",
      aiChefInsight = "Tuzsuz künefe peyniri yoksa suda bekletilip tuzu alınmış mozzarella veya dil peyniri kullanabilirsiniz."
    ),

    // 95
    Recipe(
      id = "kazandibi",
      title = "Geleneksel Karamelize Kazandibi",
      description = "Pirinç unu ve nişastalı muhallebi dibinin pudra şekeri ve tarçınla karamelize edildiği sütlü tatlı.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 25,
      difficulty = "Orta",
      defaultServings = 6,
      caloriesPerServing = 245,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "Kazandibi",
      enWikiTitle = "Kazandibi",
      imageSearchQuery = "Kazandibi Turkish caramelized milk pudding",
      emoji = "🍮",
      ingredients = listOf(
        RecipeIngredient("sut", "Tam Yağlı Süt", "1 litre", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pirinc_unu", "Pirinç Unu", "3 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("nisasta", "Mısır Nişastası", "3 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("seker", "Toz Şeker", "1 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pudra_sekeri", "Pudra Şekeri", "3 yemek kaşığı tepsiye", false, IngredientCategory.DIGER),
        RecipeIngredient("tarcin", "Tarçın", "1 çay kaşığı", true, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "1 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Süt, şeker, pirinç unu ve nişastayı karıştırarak koyu bir muhallebi pişirin ve tereyağını ekleyin.",
        "Tepsiyi yağlayıp pudra şekeri ve tarçın serpin, muhallebinin bir kepçesini yayıp ocak üstünde yakın.",
        "Kalan muhallebiyi döküp soğutun, dilimleyip rulo yaparak servis edin."
      ),
      chefTip = "Tepsiyi ocak üstünde sürekli çevirerek yakmak her noktanın eşit karamelize olmasını sağlar.",
      aiChefInsight = "Buzdolabında 4 saat soğuttuktan sonra spatulayla çok rahat rulo yapılır."
    ),

    // 96
    Recipe(
      id = "yogurtlu_revani",
      title = "Tam Kıvamında Yoğurtlu Revani",
      description = "Sünger dokulu irmikli ve yoğurtlu kekin buz gibi limonlu şerbetle buluştuğu klasik tatlı.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 8,
      caloriesPerServing = 310,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen", "Fırın"),
      wikiTitle = "Revani",
      enWikiTitle = "Basbousa",
      imageSearchQuery = "Revani Turkish semolina syrup cake",
      emoji = "🍰",
      ingredients = listOf(
        RecipeIngredient("irmik", "İrmik", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("un", "Buğday Unu", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta", "3 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yogurt", "Yoğurt", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("seker", "Toz Şeker", "3 su bardağı (şerbet dahil)", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("kabartma_tozu", "Kabartma Tozu", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("vanilya", "Vanilin", "1 paket", true, IngredientCategory.DIGER),
        RecipeIngredient("limon", "Limon Suyu & Kabuğu", "Yarım limon", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Şerbeti hazırlayıp tamamen soğumaya bırakın.",
        "Yumurta ve şekeri köpürtüp yoğurt, sıvı yağ, irmik, un ve kabartma tozunu ekleyin.",
        "180 derece fırında 30 dakika pişirin, ilk sıcağı çıkan ılık kekin üzerine soğuk şerbeti dökün."
      ),
      chefTip = "Şerbetin tamamen soğuk, tatlının ise fırından çıktıktan 5 dakika sonra ılık olması hamurlaşmayı önler.",
      aiChefInsight = "Kek harcına portakal veya limon kabuğu rendesi eklerseniz mis gibi kokar."
    ),

    // 97
    Recipe(
      id = "gullac",
      title = "Cevizli Gül Sulu Geleneksel Güllaç",
      description = "Ilık şekerli süt ve gül suyuyla ıslatılan ince güllaç yaprakları, arasında bol ceviz ve Antep fıstığı.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 5,
      difficulty = "Kolay",
      defaultServings = 8,
      caloriesPerServing = 220,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen", "Hızlı"),
      wikiTitle = "Güllaç",
      enWikiTitle = "Güllaç",
      imageSearchQuery = "Gullac Turkish milk dessert pistachio",
      emoji = "🌹",
      ingredients = listOf(
        RecipeIngredient("gullac_yapragi", "Güllaç Yaprağı", "10 yaprak", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "1.5 litre", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("seker", "Toz Şeker", "2 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("gul_suyu", "Gül Suyu", "2 yemek kaşığı", true, IngredientCategory.DIGER),
        RecipeIngredient("ceviz", "Ceviz İçi", "1.5 su bardağı iri kıyılmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("antep_fistigi", "Antep Fıstığı", "2 yemek kaşığı süsleme", true, IngredientCategory.DIGER)
      ),
      steps = listOf(
        "Süt ve şekeri şeker eriyip süt parmağınızı yakmayacak ılıklığa gelene kadar ısıtın, gül suyunu ekleyin.",
        "Güllaç yapraklarının yarısını tepsiye tek tek ılık sütle ıslatarak dizin.",
        "Ortaya bol ceviz serpin, kalan yaprakları da ıslatıp soğumaya bırakın ve fıstıkla süsleyin."
      ),
      chefTip = "Süt kaynar olursa güllaç hamurlaşır; ılık süt kullanmak püf noktasıdır.",
      aiChefInsight = "Gül suyu sevmiyorsanız 1 paket vanilinle de harika bir aroma elde edersiniz."
    ),

    // 98
    Recipe(
      id = "asure",
      title = "Bereketli Geleneksel Aşure",
      description = "Aşurelik buğday, nohut, kuru fasulye, kuru kayısı, incir ve üzümün ceviz-tarçınla harmanlandığı miras.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 50,
      difficulty = "Orta",
      defaultServings = 10,
      caloriesPerServing = 285,
      tags = listOf("Tatlı", "Vegan", "Geleneksel"),
      wikiTitle = "Aşure",
      enWikiTitle = "Ashure",
      imageSearchQuery = "Asure Turkish Noah pudding dessert",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("asurelik_bugday", "Aşurelik Buğday", "2 su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("nohut", "Haşlanmış Nohut", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_fasulye", "Haşlanmış Kuru Fasulye", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kuru_kayisi", "Kuru Kayısı", "10 adet doğranmış", false, IngredientCategory.DIGER),
        RecipeIngredient("kuru_incir", "Kuru İncir", "5 adet doğranmış", true, IngredientCategory.DIGER),
        RecipeIngredient("kuru_uzum", "Kuru Üzüm", "1 çay bardağı", false, IngredientCategory.DIGER),
        RecipeIngredient("seker", "Toz Şeker", "2.5 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("ceviz", "Ceviz & Fındık", "1 kase süsleme", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tarcin", "Tarçın", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Aşurelik buğdayı bir gece önceden ıslatıp haşlayın ve özleşmesi için nişastasını salana kadar kaynatın.",
        "Haşlanmış nohut, kuru fasulye, doğranmış kuru kayısı ve üzümü ekleyip 15 dakika pişirin.",
        "Şekeri katıp kaynatın, son anda kararmaması için doğranmış inciri ekleyin; ceviz ve tarçınla süsleyin."
      ),
      chefTip = "Kuru inciri mutlaka son 5 dakikada veya kaselere paylaştırırken ekleyin ki aşure kararmasın.",
      aiChefInsight = "İçine 2 adet karanfil kaynatılmış su veya portakal kabuğu rendesi muhteşem koku verir."
    ),

    // 99
    Recipe(
      id = "sekerpare",
      title = "Pastane Usulü Fındıklı Şekerpare",
      description = "Ağızda dağılan irmikli kurabiye hamuru ve üzerinde kavrulmuş fındığıyla şerbetli tatlı klasiği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 8,
      caloriesPerServing = 290,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen", "Fırın"),
      wikiTitle = "Şekerpare",
      enWikiTitle = "Şekerpare",
      imageSearchQuery = "Sekerpare Turkish syrup cookies hazelnut",
      emoji = "🍪",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "2.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("irmik", "İrmik", "3 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "125 gram oda sıcaklığında", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yumurta", "Yumurta", "2 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pudra_sekeri", "Pudra Şekeri", "Yarım su bardağı", false, IngredientCategory.DIGER),
        RecipeIngredient("kabartma_tozu", "Kabartma Tozu", "1 paket", false, IngredientCategory.DIGER),
        RecipeIngredient("findik", "Bütün Fındık", "20 adet", false, IngredientCategory.DIGER),
        RecipeIngredient("seker", "Toz Şeker", "2.5 su bardağı şerbet için", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Şerbeti kaynatıp soğumaya alın.",
        "Tereyağı, pudra şekeri, yumurta, irmik, kabartma tozu ve unu yoğurup ceviz büyüklüğünde şekillendirin.",
        "Ortalarına fındık batırıp 180 derecede 25 dakika pişirin, sıcak tatlıya soğuk şerbeti dökün."
      ),
      chefTip = "Hamurun çatlamaması ve kıyır olması için unu azar azar ekleyip kulak memesi kıvamında tutun.",
      aiChefInsight = "Fındık yerine yumurta sarısı sürüp çatalla çizik atarak da pastane şekerparesi yapabilirsiniz."
    ),

    // 100
    Recipe(
      id = "un_helvasi",
      title = "Cevizli Pekmezli Anne Un Helvası",
      description = "Sabırla kavrulan mis kokulu tereyağlı unun pekmezli sütlü şerbet ve cevizle kaşık şekli verilmiş hali.",
      prepTimeMinutes = 5,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 340,
      tags = listOf("Tatlı", "Geleneksel", "Ekonomik", "Vejetaryen"),
      wikiTitle = "Un_helvası",
      enWikiTitle = "Flour_halva",
      imageSearchQuery = "Un helvasi Turkish flour halva walnut",
      emoji = "🍯",
      ingredients = listOf(
        RecipeIngredient("un", "Buğday Unu", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "100 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("seker", "Toz Şeker", "1 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pekmez", "Üzüm Pekmezi", "2 yemek kaşığı", true, IngredientCategory.DIGER),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Tereyağı ve sıvı yağda unu kısık ateşte sürekli karıştırarak rengi koyulaşana dek 20 dakika kavurun.",
        "Ayrı kapta süt, su, şeker ve pekmezi eritip sıcak unun üzerine yavaşça dökün ve hızla karıştırın.",
        "Ceviz içini ekleyip kaşıkla şekil vererek ılık servis edin."
      ),
      chefTip = "Şerbeti dökerken ocağı en kısığa alın ve sıçramaması için yavaşça ekleyin.",
      aiChefInsight = "Sadece su yerine yarı yarıya süt kullanmak helvanın kıvamını kadife gibi yapar."
    )
  )
}
