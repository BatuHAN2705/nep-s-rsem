package com.example.data

object RecipeDatabasePart1 {
  val list = listOf(
    // 1
    Recipe(
      id = "menemen",
      title = "Geleneksel Menemen",
      description = "Zeytinyağında sotelenmiş tatlı köy biberleri, sulu tarla domatesleri ve tam kıvamında yumurtayla yapılan Türk mutfağının efsanesi.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 245,
      tags = listOf("Hızlı", "Ekonomik", "Vejetaryen", "Kahvaltı"),
      wikiTitle = "Menemen_(yemek)",
      enWikiTitle = "Menemen_(food)",
      imageSearchQuery = "Menemen Turkish egg dish",
      emoji = "🍳",
      ingredients = listOf(
        RecipeIngredient("yumurta", "Yumurta", "3 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates", "Domates", "3 adet orta boy", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet sivri biber", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "1 tatlı kaşığı", true, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tuz", "Tuz", "1 çay kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("pul_biber", "Pul Biber", "Yarım çay kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Biberleri ince halka doğrayın. Domateslerin kabuklarını soyup küp küp doğrayın.",
        "Tavada zeytinyağı ve tereyağını eritin. Biberleri ekleyip kokusu çıkana kadar hafifçe soteleyin.",
        "Doğranmış domatesleri ekleyin. Kapağı kapatıp domatesler suyunu salıp çekene dek pişirin.",
        "Tuz ve baharatları ekleyin. Yumurtaları kırıp beyazı pişene kadar karıştırın."
      ),
      chefTip = "Domateslerin kabuklarını soyun ve yumurtayı kurutmadan hafif sulu bırakın.",
      aiChefInsight = "Dolapta biber yoksa taze soğan veya kapya biberle de enfes olur."
    ),

    // 2
    Recipe(
      id = "karniyarik",
      title = "Fırında Anne Usulü Karnıyarık",
      description = "Köz tadında hafif kızartılmış patlıcanların arasına gizlenen nefis kıymalı, soğanlı ve domatesli harç.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 35,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 380,
      tags = listOf("Geleneksel", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Karnıyarık",
      enWikiTitle = "Karnıyarık",
      imageSearchQuery = "Karniyarik Turkish stuffed eggplant",
      emoji = "🍆",
      ingredients = listOf(
        RecipeIngredient("patlican", "Patlıcan", "4 adet orta boy", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "250 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "2 adet ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Patlıcanları alacalı soyup tuzlu suda bekletin, kurulayıp yumuşatın.",
        "Tavada soğan, sarımsak ve kıymayı kavurun. Biber, domates ve salçayı ekleyip pişirin.",
        "Patlıcanların ortasını yarıp kıymalı harç ile doldurun, fırında 25 dakika pişirin."
      ),
      chefTip = "Patlıcanları tuzlu suda bekletmek acısını alır.",
      aiChefInsight = "Kızartmak yerine fırında 200 derecede közleyerek kaloriyi düşürebilirsiniz."
    ),

    // 3
    Recipe(
      id = "mercimek_corbasi",
      title = "Lokanta Usulü Mercimek Çorbası",
      description = "Havuç, patates ve soğanla pişen ipeksi kırmızı mercimek çorbası; tereyağlı pul biber sosu ile.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 185,
      tags = listOf("Hızlı", "Ekonomik", "Vegan", "Çorba"),
      wikiTitle = "Mercimek_çorbası",
      enWikiTitle = "Lentil_soup",
      imageSearchQuery = "Mercimek corbasi Turkish lentil soup",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("kirmizi_mercimek", "Kırmızı Mercimek", "1.5 su bardağı yıkanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet iri", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet küçük", true, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "1 adet küçük", true, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pul_biber", "Pul Biber & Nane", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "Yarım adet", true, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Soğan, havuç ve patatesi soteleyin, mercimekleri ekleyip sıcak suyla kaynatın.",
        "Sebzeler yumuşayınca pürüzsüz kıvama gelene dek el blenderından geçirin.",
        "Üzerine kızdırılmış tereyağlı nane ve pul biber gezdirin."
      ),
      chefTip = "Eklenen küçük bir havuç çorbaya altın rengi verir.",
      aiChefInsight = "Patates yoksa 1 tatlı kaşığı un ile aynı kıvamı yakalayabilirsiniz."
    ),

    // 4
    Recipe(
      id = "kuru_fasulye",
      title = "Tereyağlı Kuru Fasulye & Pilav",
      description = "Lokum gibi pişen İspir fasulyesi, salçalı sosu ve tane tane dökülen tereyağlı pirinç pilavı.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 45,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 420,
      tags = listOf("Ekonomik", "Vejetaryen", "Geleneksel"),
      wikiTitle = "Kuru_fasulye",
      enWikiTitle = "Kuru_fasulye",
      imageSearchQuery = "Kuru fasulye pilav Turkish beans",
      emoji = "🫘",
      ingredients = listOf(
        RecipeIngredient("kuru_fasulye", "Kuru Fasulye", "2 su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 büyük baş", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pirinc", "Pirinç", "1.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sehriye", "Tel Şehriye", "Yarım çay bardağı", true, IngredientCategory.BAKLIYAT)
      ),
      steps = listOf(
        "Tereyağında soğanı pembeleştirin, salçaları kavurun.",
        "Haşlanmış fasulyeleri ve sıcak suyu ekleyip kısık ateşte özleşene dek pişirin.",
        "Ayrı tencerede tereyağında şehriyeli pirinç pilavını demleyin."
      ),
      chefTip = "Haşlarken içine bir çimdik kimyon atmak gazını alır.",
      aiChefInsight = "Sucuk veya pastırma ilavesiyle lezzeti katlayabilirsiniz."
    ),

    // 5
    Recipe(
      id = "hunkar_begendi",
      title = "Saray Usulü Hünkar Beğendi",
      description = "Köz patlıcanlı ipeksi beğendi yatağında, yumuşacık pişmiş lokum dana kuşbaşı.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 40,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 480,
      tags = listOf("Geleneksel", "Et Yemeği", "Saray Mutfağı"),
      wikiTitle = "Hünkarbeğendi",
      enWikiTitle = "Hünkârbeğendi",
      imageSearchQuery = "Hunkar begendi Turkish dish",
      emoji = "👑",
      ingredients = listOf(
        RecipeIngredient("kusbasi", "Dana Kuşbaşı", "400 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patlican", "Patlıcan", "4 adet közlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "1.5 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "1.5 su bardağı ılık", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kasar", "Rende Kaşar", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kuşbaşı etleri soğan ve salçayla yumuşayana dek pişirin.",
        "Tereyağında unu kavurun, köz patlıcanları ve sütü ekleyip kaşarla bağlayın.",
        "Tabağa beğendiyi yayın, ortasına etli harcı dökün."
      ),
      chefTip = "Beğendiye çok az muskat rendesi saray lezzeti katar.",
      aiChefInsight = "Patlıcanları ocak ateşinde közlerseniz duman aroması geçer."
    ),

    // 6
    Recipe(
      id = "anne_koftesi",
      title = "Anne Usulü Izgara Köfte & Piyaz",
      description = "Dışı nar gibi kızarmış, içi sulu dana köftesi; yanında sumaklı taze soğanlı piyaz.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 390,
      tags = listOf("Hızlı", "Et Yemeği", "Geleneksel"),
      wikiTitle = "Köfte",
      enWikiTitle = "Kofta",
      imageSearchQuery = "Turkish grilled meatballs kofte",
      emoji = "🍖",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "500 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("galeta_unu", "Galeta Unu", "Yarım su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kimyon", "Kimyon & Karabiber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kıymayı soğan, yumurta, galeta unu ve baharatlarla 8 dakika yoğurun.",
        "Yassı köfteler yapıp döküm tavada iki tarafını da kızartın."
      ),
      chefTip = "Köfte harcına yarım çay bardağı maden suyu eklerseniz pamuk gibi olur.",
      aiChefInsight = "Pişirmeden önce dolapta 20 dakika dinlendirmek şeklini korur."
    ),

    // 7
    Recipe(
      id = "yayla_corbasi",
      title = "Geleneksel Naneli Yayla Çorbası",
      description = "Bol yoğurt, pirinç ve yumurta terbiyesiyle mayhoş; üzeri kızdırılmış tereyağlı nane ile.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 160,
      tags = listOf("Hızlı", "Ekonomik", "Vejetaryen", "Çorba"),
      wikiTitle = "Yayla_çorbası",
      enWikiTitle = "Yayla_çorbası",
      imageSearchQuery = "Yayla corbasi yogurt soup",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("yogurt", "Köy Yoğurdu", "2 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pirinc", "Pirinç", "Yarım çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta Sarısı", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "1 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane", "1.5 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Pirinçleri haşlayın. Yoğurt, yumurta sarısı ve unu çırpıp ılıklaştırarak tencereye ekleyin.",
        "Kaynayınca tuzu ekleyin, tereyağlı nane gezdirin."
      ),
      chefTip = "Tuzu en son atın ki yoğurt kesilmesin.",
      aiChefInsight = "Süzme yoğurt kullanırsanız çorba kıvamı çok daha kadifemsi olur."
    ),

    // 8
    Recipe(
      id = "ezogelin_corbasi",
      title = "Hakiki Gaziantep Ezogelin Çorbası",
      description = "Kırmızı mercimek, pirinç ve bulgurun domates salçası, nane ve tereyağında kavrularak piştiği çorba.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 195,
      tags = listOf("Hızlı", "Ekonomik", "Vegan", "Çorba"),
      wikiTitle = "Ezogelin_çorbası",
      enWikiTitle = "Ezogelin_soup",
      imageSearchQuery = "Ezogelin corbasi Turkish soup",
      emoji = "🍲",
      ingredients = listOf(
        RecipeIngredient("kirmizi_mercimek", "Kırmızı Mercimek", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("bulgur", "Pilavlık Bulgur", "1 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("pirinc", "Pirinç", "1 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane & Pul Biber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Mercimek, pirinç ve bulguru sıcak suda haşlayın.",
        "Ayrı tavada tereyağında soğan, sarımsak, salça ve naneyi kavurup çorbaya katın."
      ),
      chefTip = "Ezogelin blenderdan geçirilmez, taneli yenir.",
      aiChefInsight = "Tavuk suyuyla pişirildiğinde lezzeti ikiye katlanır."
    ),

    // 9
    Recipe(
      id = "zeytinyagli_enginar",
      title = "Ege Usulü Zeytinyağlı Enginar",
      description = "Taze bezelye, küp havuç ve patatesle doldurulmuş enginar çanakları; sızma zeytinyağı ve dereotuyla.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 170,
      tags = listOf("Vegan", "Glutensiz", "Zeytinyağlı"),
      wikiTitle = "Zeytinyağlı_enginar",
      enWikiTitle = "Artichoke_with_olive_oil",
      imageSearchQuery = "Zeytinyagli enginar stuffed artichoke",
      emoji = "🥬",
      ingredients = listOf(
        RecipeIngredient("enginar", "Enginar Çanağı", "4 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "1 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("bezelye", "Bezelye", "1 çay bardağı", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "1 adet limon", false, IngredientCategory.SEBZE),
        RecipeIngredient("dereotu", "Dereotu", "Yarım demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Enginarları tencereye dizip içlerine sebze garnitürünü doldurun.",
        "Limonlu, zeytinyağlı sıcak suyu verip kısık ateşte pişirin."
      ),
      chefTip = "Tencerede kapağı kapalı soğumaya bırakın.",
      aiChefInsight = "Enginarları limonlu suda bekletmek kararmalarını önler."
    ),

    // 10
    Recipe(
      id = "tavuk_but_patates",
      title = "Fırında Baharatlı Patatesli Tavuk But",
      description = "Kekik, sarımsak, salça ve zeytinyağlı sosla fırınlanan çıtır tavuk butları ve elma dilim patatesler.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 40,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 440,
      tags = listOf("Hızlı", "Et Yemeği", "Glutensiz"),
      imageSearchQuery = "Roasted chicken drumsticks potatoes",
      emoji = "🍗",
      ingredients = listOf(
        RecipeIngredient("tavuk_but", "Tavuk But", "4 adet", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patates", "Patates", "3 adet elma dilim", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet", true, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("kekik", "Kekik & Pul Biber", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tavuk ve patatesleri salçalı baharatlı sosla harmanlayıp tepsiye dizin.",
        "200 derece fırında 40 dakika nar gibi kızarana dek pişirin."
      ),
      chefTip = "Butlara bıçakla çizik atarsanız sos içine işler.",
      aiChefInsight = "Üzerine yoğurtlu sos sürerek fırınlarsanız derisi altın rengi olur."
    ),

    // 11
    Recipe(
      id = "kiymali_ispanak",
      title = "Yoğurtlu Kıymalı Ispanak Yemeği",
      description = "Taze ıspanak yaprakları, kavrulmuş kıyma, pirinç ve salçalı sos; sarımsaklı yoğurt eşliğinde.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 260,
      tags = listOf("Hızlı", "Ekonomik", "Et Yemeği"),
      wikiTitle = "Ispanak_yemeği",
      imageSearchQuery = "Turkish cooked spinach yogurt",
      emoji = "🥬",
      ingredients = listOf(
        RecipeIngredient("ispanak", "Taze Ispanak", "500 gram", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "150 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("pirinc", "Pirinç", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("yogurt", "Yoğurt", "1 kase", true, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Soğan ve kıymayı kavurun, salça ve doğranmış ıspanakları ekleyin.",
        "Pirinci ekleyip az sıcak suyla kısık ateşte pişirin, yoğurtla sunun."
      ),
      chefTip = "Ispanakları sirkeli suda birkaç kez yıkayın.",
      aiChefInsight = "Kıyma yerine haşlanmış nohutla vejetaryen yapabilirsiniz."
    ),

    // 12
    Recipe(
      id = "sigara_boregi",
      title = "Çıtır Peynirli Sigara Böreği",
      description = "İncecik yufkaların arasına sarılan maydanozlu beyaz peynir harcı; çıtır kızaran çay klasiği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 10,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 290,
      tags = listOf("Hızlı", "Ekonomik", "Vejetaryen", "Börek"),
      wikiTitle = "Sigara_böreği",
      enWikiTitle = "Sigara_böreği",
      imageSearchQuery = "Sigara boregi Turkish cheese rolls",
      emoji = "🥐",
      ingredients = listOf(
        RecipeIngredient("yufka", "Taze Yufka", "2 adet üçgen", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir / Lor", "200 gram", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sivi_yag", "Kızartma Yağı", "1 su bardağı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Peynir ve maydanozu karıştırıp yufkalara paylaştırın.",
        "Sıkıca sarıp ucunu ıslatın, kızgın yağda altın sarısı kızartın."
      ),
      chefTip = "Uçlarını suya batırmak açılmasını önler.",
      aiChefInsight = "Fırında 200 derecede hafifçe pişirebilirsiniz."
    ),

    // 13
    Recipe(
      id = "ali_nazik",
      title = "Gaziantep Usulü Ali Nazik Kebabı",
      description = "Sarımsaklı süzme yoğurtlu köz patlıcan yatağında, tereyağında sotelenmiş kıyma.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 360,
      tags = listOf("Hızlı", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Alinazik_kebabı",
      enWikiTitle = "Alinazik_kebab",
      imageSearchQuery = "Alinazik kebab Turkish",
      emoji = "🥙",
      ingredients = listOf(
        RecipeIngredient("patlican", "Patlıcan", "3 adet közlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "300 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Köz patlıcanı sarımsaklı süzme yoğurtla karıştırıp tabağa yayın.",
        "Kıymayı tereyağında kavurup yoğurtlu patlıcanın üzerine dökün."
      ),
      chefTip = "Patlıcanın ılık olması yoğurdu kesmez.",
      aiChefInsight = "Kuşbaşı kuzu etiyle de mükemmel uyum sağlar."
    ),

    // 14
    Recipe(
      id = "zeytinyagli_taze_fasulye",
      title = "Ege Usulü Zeytinyağlı Taze Fasulye",
      description = "Kılçıksız fasulye, bol domates, zeytinyağı ve sarımsakla hiç su eklenmeden pişen yaz klasiği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 155,
      tags = listOf("Vegan", "Vejetaryen", "Zeytinyağlı"),
      wikiTitle = "Zeytinyağlı_taze_fasulye",
      imageSearchQuery = "Zeytinyagli taze fasulye green beans",
      emoji = "🫛",
      ingredients = listOf(
        RecipeIngredient("taze_fasulye", "Taze Fasulye", "500 gram", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "3 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "2 adet piyazlık", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("seker", "Toz Şeker", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tencereye soğan, fasulye ve rendelenmiş domatesleri kat kat dizin.",
        "Zeytinyağı, tuz ve şekeri döküp en kısık ateşte susuz 30 dakika pişirin."
      ),
      chefTip = "Domatesin kendi buharıyla pişirmek lezzeti hapseder.",
      aiChefInsight = "Soğuduktan sonra üzerine soğuk sızma zeytinyağı gezdirin."
    ),

    // 15
    Recipe(
      id = "antakya_kisiri",
      title = "Geleneksel Antakya Kısırı",
      description = "İnce bulgurun bol biber salçası, nar ekşisi, zeytinyağı, taze soğan ve maydanozla yoğrulması.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 0,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 280,
      tags = listOf("Hızlı", "Vegan", "Ekonomik", "Meze"),
      wikiTitle = "Kısır",
      enWikiTitle = "Kısır",
      imageSearchQuery = "Kisir Turkish bulgur salad",
      emoji = "🥗",
      ingredients = listOf(
        RecipeIngredient("ince_bulgur", "Köftelik İnce Bulgur", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("biber_salcasi", "Biber Salçası", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nar_eksisi", "Nar Ekşisi", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("taze_sogan", "Taze Soğan", "5 dal", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Bulguru salçayla 10 dakika yoğurarak yumuşatın.",
        "Nar ekşisi, zeytinyağı ve ince kıyılmış yeşillikleri ekleyip harmanlayın."
      ),
      chefTip = "Bulgur sıcak suyla ıslatılmaz, salçayla ovularak açılır.",
      aiChefInsight = "Marul yaprakları ve turşuyla sunulması önerilir."
    ),

    // 16
    Recipe(
      id = "kremali_mantar_tavuk",
      title = "Kremalı Mantarlı Tavuk Sote",
      description = "Tavuk parçaları, tereyağında sote kültür mantarları, sarımsak ve kıvamlı krema sosu.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 380,
      tags = listOf("Hızlı", "Glutensiz", "Yüksek Protein"),
      imageSearchQuery = "Creamy mushroom chicken skillet",
      emoji = "🍄",
      ingredients = listOf(
        RecipeIngredient("tavuk_gogsu", "Tavuk Göğsü", "400 gram jülyen", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("mantar", "Kültür Mantarı", "250 gram", false, IngredientCategory.SEBZE),
        RecipeIngredient("krema", "Sıvı Krema", "1 paket", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kekik", "Kekik", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tavukları ve mantarları yüksek ateşte soteleyin.",
        "Sarımsak, krema ve kekiği ekleyip 5 dakika kısık ateşte çektirin."
      ),
      chefTip = "Mantarları yıkamak yerine nemli bezle silin.",
      aiChefInsight = "Krema yoksa süt ve un ile sos yapabilirsiniz."
    ),

    // 17
    Recipe(
      id = "zeytinyagli_sarma",
      title = "Zeytinyağlı Yaprak Sarma",
      description = "Asma yapraklarına sarılan baharatlı, naneli pirinç dolması; zeytinyağlıların şahı.",
      prepTimeMinutes = 35,
      cookTimeMinutes = 40,
      difficulty = "Orta",
      defaultServings = 6,
      caloriesPerServing = 220,
      tags = listOf("Zeytinyağlı", "Vegan", "Geleneksel"),
      wikiTitle = "Yaprak_sarması",
      enWikiTitle = "Sarma_(food)",
      imageSearchQuery = "Yaprak sarma stuffed vine leaves",
      emoji = "🍃",
      ingredients = listOf(
        RecipeIngredient("asma_yapragi", "Asma Yaprağı", "300 gram", false, IngredientCategory.SEBZE),
        RecipeIngredient("pirinc", "Baldo Pirinç", "1.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nane", "Kuru Nane & Tarçın", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "1 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Zeytinyağında soğan, pirinç ve baharatları kavurup az suyla demleyin.",
        "Yaprakların içine sarıp tencereye dizin, limon ve zeytinyağıyla kısık ateşte pişirin."
      ),
      chefTip = "Üzerine porselen tabak kapatmak açılmayı önler.",
      aiChefInsight = "İçine kuş üzümü veya fıstık ilavesi geleneksel dokunuştur."
    ),

    // 18
    Recipe(
      id = "patates_oturtma",
      title = "Fırında Kıymalı Patates Oturtma",
      description = "Halka patatesler, kıymalı biberli harç ve domates sosuyla fırında pişen akşam yemeği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 350,
      tags = listOf("Hızlı", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Patates_oturtma",
      imageSearchQuery = "Patates oturtma Turkish baked potato meat",
      emoji = "🥔",
      ingredients = listOf(
        RecipeIngredient("patates", "Patates", "4 adet halka doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "250 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Patatesleri tepsiye dizin. Kıymayı soğan ve salçayla kavurup üzerine yayın.",
        "Salçalı sıcak su döküp 190 derecede 30 dakika fırınlayın."
      ),
      chefTip = "Patatesleri çok ince doğramayın.",
      aiChefInsight = "Üzerine kaşar serpip graten havası verebilirsiniz."
    ),

    // 19
    Recipe(
      id = "imam_bayildi",
      title = "Hakiki İmam Bayıldı",
      description = "Karamelize edilmiş bol piyazlık soğan, sarımsak ve domatesle pişen zeytinyağlı patlıcan.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 210,
      tags = listOf("Zeytinyağlı", "Vegan", "Vejetaryen"),
      wikiTitle = "İmam_bayıldı",
      enWikiTitle = "İmam_bayıldı",
      imageSearchQuery = "Imam bayildi Turkish eggplant",
      emoji = "🍆",
      ingredients = listOf(
        RecipeIngredient("patlican", "Patlıcan", "4 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "6 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım su bardağı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Patlıcanları alacalı soyup hafif yumuşatın.",
        "Zeytinyağında soğanı ve domatesi karamelize edip patlıcanların içine doldurun ve kısık ateşte pişirin."
      ),
      chefTip = "Soğanı bol tutup kısık ateşte karamelize edin.",
      aiChefInsight = "1 gün dolapta bekletildiğinde lezzeti oturur."
    ),

    // 20
    Recipe(
      id = "firin_sutlac",
      title = "Geleneksel Fırın Sütlaç",
      description = "Pirinç ve taze sütün vanilyayla dansı; fırında üzeri nar gibi yanmış geleneksel tatlı.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 230,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "Sütlaç",
      enWikiTitle = "Sutlac",
      imageSearchQuery = "Firin sutlac Turkish baked rice pudding",
      emoji = "🍮",
      ingredients = listOf(
        RecipeIngredient("sut", "Tam Yağlı Süt", "1 litre", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("pirinc", "Pirinç", "Yarım su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("seker", "Toz Şeker", "1 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("nisasta", "Nişasta", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta Sarısı", "1 adet", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Pirinçleri haşlayıp süt ve şekerle kaynatın. Nişasta ve yumurta sarısıyla kıvam aldırın.",
        "Güveçlere paylaştırıp fırının üst ızgarasında kızartın."
      ),
      chefTip = "Tepsinin tabanına soğuk su koymak altının kurumasını önler.",
      aiChefInsight = "Fırına vermeden önce 10 dakika kabuk bağlatın."
    ),

    // 21
    Recipe(
      id = "saksuka",
      title = "Zeytinyağlı Sarımsaklı Şakşuka",
      description = "Kızarmış patlıcan ve kabakların sarımsaklı zengin domates sosuyla buluştuğu yaz mezesi.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 195,
      tags = listOf("Vegan", "Vejetaryen", "Meze"),
      wikiTitle = "Şakşuka_(meze)",
      imageSearchQuery = "Turkish saksuka eggplant tomato",
      emoji = "🍅",
      ingredients = listOf(
        RecipeIngredient("patlican", "Patlıcan", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("kabak", "Kabak", "1 adet", true, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "3 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "4 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Patlıcan ve kabakları az yağda soteleyip tabağa alın.",
        "Tavada sarımsak ve domates sosunu pişirip sebzelerin üzerine gezdirin."
      ),
      chefTip = "Sosa yarım çay kaşığı şeker atmak asidi kırar.",
      aiChefInsight = "Yanına süzme yoğurt koyarak servis edin."
    ),

    // 22
    Recipe(
      id = "sehriyeli_bulgur_pilavi",
      title = "Tereyağlı Şehriyeli Bulgur Pilavı",
      description = "Arpa şehriyeli, tereyağlı ve domates salçalı tane tane dökülen lezzetli köy pilavı.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 240,
      tags = listOf("Ekonomik", "Vejetaryen", "Pilav"),
      wikiTitle = "Bulgur_pilavı",
      imageSearchQuery = "Bulgur pilavi Turkish pilaf",
      emoji = "🌾",
      ingredients = listOf(
        RecipeIngredient("bulgur", "Pilavlık Bulgur", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("arpa_sehriye", "Arpa Şehriye", "Yarım çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağında şehriyeleri kavurun, salça ve bulguru ekleyip 2 dakika çevirin.",
        "Sıcak suyu ekleyip kısık ateşte suyunu çekene kadar demleyin."
      ),
      chefTip = "Demlenirken kapağın altına kağıt havlu koyun.",
      aiChefInsight = "İçine küçük doğranmış yeşil biber de eklenebilir."
    ),

    // 23
    Recipe(
      id = "tavuklu_sehriye_corbasi",
      title = "Tavuklu Tel Şehriye Çorbası",
      description = "Didilmiş tavuk göğsü, tel şehriye, tereyağı, domates ve limonla pişen sıcacık şifa çorbası.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 175,
      tags = listOf("Hızlı", "Çorba", "Şifa"),
      wikiTitle = "Şehriye_çorbası",
      imageSearchQuery = "Chicken vermicelli noodle soup",
      emoji = "🍜",
      ingredients = listOf(
        RecipeIngredient("tavuk_gogsu", "Tavuk Göğsü", "200 gram haşlanmış didilmiş", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sehriye", "Tel Şehriye", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "Yarım adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", true, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Tereyağında salçayı kavurun, tavuk suyunu ekleyin.",
        "Kaynayınca şehriyeleri ve didilmiş tavukları ekleyip 10 dakika pişirin, maydanozla sunun."
      ),
      chefTip = "Tavuğun kendi haşlama suyunu kullanmak lezzeti artırır.",
      aiChefInsight = "Bol karabiber ve limon ile grip döneminde birebirdir."
    ),

    // 24
    Recipe(
      id = "domates_corbasi",
      title = "Kaşarlı Fırın Domates Çorbası",
      description = "Közlenmiş domates, tereyağlı un, süt ve üzerine bol rendelenmiş eriyen kaşar peyniri.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 190,
      tags = listOf("Hızlı", "Vejetaryen", "Çorba"),
      wikiTitle = "Domates_çorbası",
      enWikiTitle = "Tomato_soup",
      imageSearchQuery = "Domates corbasi Turkish tomato soup",
      emoji = "🍅",
      ingredients = listOf(
        RecipeIngredient("domates", "Domates", "4 adet olgun", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kasar", "Rende Kaşar", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağında unu hafif kokusu çıkana kadar kavurun, salça ve rendelenmiş domatesi ekleyin.",
        "Sıcak suyla kaynatıp blenderdan geçirin, sütü ekleyip rende kaşarla servis edin."
      ),
      chefTip = "Unu çok yakmadan kavurmak pürüzsüz kıvam sağlar.",
      aiChefInsight = "Kıtır ekmek küpleriyle sunum yapabilirsiniz."
    ),

    // 25
    Recipe(
      id = "haydari",
      title = "Geleneksel Süzme Yoğurtlu Haydari",
      description = "Süzme yoğurt, beyaz peynir, dövülmüş sarımsak, tereyağında kızdırılmış nane ve zeytinyağı.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 5,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 145,
      tags = listOf("Hızlı", "Vejetaryen", "Meze", "Glutensiz"),
      wikiTitle = "Haydari",
      enWikiTitle = "Haydari",
      imageSearchQuery = "Haydari Turkish yogurt meze",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "100 gram ezilmiş", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Süzme yoğurt ve çatalla ezilmiş beyaz peyniri sarımsakla pürüzsüz çırpın.",
        "Küçük tavada tereyağında naneyi hafifçe kızdırıp ılıyınca yoğurda karıştırın, zeytinyağıyla sunun."
      ),
      chefTip = "Beyaz peyniri iyice ezmek krema dokusu kazandırır.",
      aiChefInsight = "Ceviz içi ilavesiyle lezzeti zenginleştirebilirsiniz."
    )
  )
}
