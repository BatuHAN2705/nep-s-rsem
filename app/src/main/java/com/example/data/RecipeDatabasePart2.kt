package com.example.data

object RecipeDatabasePart2 {
  val list = listOf(
    // 26
    Recipe(
      id = "mercimek_koftesi",
      title = "Geleneksel Mercimek Köftesi",
      description = "Kırmızı mercimek ve ince bulgurun salça, taze soğan, maydanoz ve nar ekşisiyle yoğrulmuş hali.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 230,
      tags = listOf("Vegan", "Ekonomik", "Meze"),
      wikiTitle = "Mercimek_köftesi",
      enWikiTitle = "Mercimek_köftesi",
      imageSearchQuery = "Mercimek koftesi lentil balls",
      emoji = "🥙",
      ingredients = listOf(
        RecipeIngredient("kirmizi_mercimek", "Kırmızı Mercimek", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("ince_bulgur", "Köftelik İnce Bulgur", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("maydanoz", "Maydanoz & Taze Soğan", "Yarımşar demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Mercimeği 3 bardak suda haşlayıp ocaktan alın, ince bulguru ekleyip kapağı kapalı 15 dakika şişmeye bırakın.",
        "Zeytinyağında soğanı ve salçayı kavurup bulgurlu harca ekleyin, yeşilliklerle yoğurup sıkım yapın."
      ),
      chefTip = "Bulguru ekledikten sonra tencerenin kapağını mutlaka kapalı tutun.",
      aiChefInsight = "Limon suyu ve marul yapraklarıyla servis edilir."
    ),

    // 27
    Recipe(
      id = "kayseri_mantisi",
      title = "Sarımsaklı Yoğurtlu Mantı",
      description = "Kıymalı el açması mantı taneleri; bol sarımsaklı süzme yoğurt ve kızdırılmış tereyağlı salça sosu.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 15,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 410,
      tags = listOf("Geleneksel", "Et Yemeği", "Hamur İşi"),
      wikiTitle = "Mantı",
      enWikiTitle = "Manti_(food)",
      imageSearchQuery = "Turkish manti yogurt dumplings",
      emoji = "🥟",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "200 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("un", "Buğday Unu", "2 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yogurt", "Yoğurt", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "3 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane & Sumak", "1'er tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Un, yumurta ve suyla sert hamur yoğurup açın, kıymalı harç koyup minik bohçalar kapatın.",
        "Tuzlu kaynar suda 10 dakika haşlayın, sarımsaklı yoğurt ve tereyağlı sosla sunun."
      ),
      chefTip = "Haşlama suyundan 1 kepçe sosa katmak aromayı bağlar.",
      aiChefInsight = "Üzerine sumak ve kuru nane serpmek vazgeçilmezdir."
    ),

    // 28
    Recipe(
      id = "tepsi_boregi",
      title = "Fırında Kıymalı Patatesli Tepsi Böreği",
      description = "Çıtır çıtır taze yufka katları arasında kavrulmuş kıymalı ve baharatlı patates harcı.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 6,
      caloriesPerServing = 340,
      tags = listOf("Börek", "Et Yemeği", "Geleneksel"),
      wikiTitle = "Tepsi_böreği",
      imageSearchQuery = "Tepsi boregi Turkish baked pastry",
      emoji = "🥧",
      ingredients = listOf(
        RecipeIngredient("yufka", "Taze Yufka", "3 adet", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kiyma", "Dana Kıyma", "250 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patates", "Patates", "2 adet haşlanmış ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sut", "Süt", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("yumurta", "Yumurta", "1 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("susam", "Susam & Çörek Otu", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kıymayı soğan ve patatesle kavurup baharatlayın.",
        "Tepsiye yufkaları sütlü yumurtalı sosla ıslatarak serin, ortasına harcı koyup kapatın.",
        "190 derece fırında üzeri kızarana dek 35 dakika pişirin."
      ),
      chefTip = "Fırından çıkınca üzerine temiz bez örtüp 10 dakika dinlendirin.",
      aiChefInsight = "Süt ve maden suyu karışımı böreği kabartır."
    ),

    // 29
    Recipe(
      id = "zeytinyagli_pirasa",
      title = "Havuçlu Zeytinyağlı Pırasa",
      description = "Havuç, pirinç ve zeytinyağıyla pişen, taze limon suyuyla tatlanan hafif kış yemeği.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 150,
      tags = listOf("Zeytinyağlı", "Vegan", "Düşük Kalori"),
      wikiTitle = "Zeytinyağlı_pırasa",
      imageSearchQuery = "Zeytinyagli pirasa braised leeks carrots",
      emoji = "🎋",
      ingredients = listOf(
        RecipeIngredient("pirasa", "Pırasa", "500 gram verev doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "2 adet halka doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("pirinc", "Pirinç", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "1 adet limon", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Zeytinyağında havuçları ve pırasaları hafifçe soteleyin.",
        "Yıkanmış pirinci, limon suyunu ve sıcak suyu ekleyip kısık ateşte pişirin."
      ),
      chefTip = "Taze sıkılmış portakal suyu da eklenebilir.",
      aiChefInsight = "Soğuk servis yapıldığında zeytinyağlı lezzeti daha belirgindir."
    ),

    // 30
    Recipe(
      id = "karnabahar_graten",
      title = "Fırında Kaşarlı Karnabahar Graten",
      description = "Hafif haşlanmış karnabaharlar, tereyağlı beşamel sos ve bol eriyen kaşar peyniri.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 25,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 280,
      tags = listOf("Vejetaryen", "Fırın"),
      enWikiTitle = "Cauliflower_cheese",
      imageSearchQuery = "Cauliflower gratin baked cheese",
      emoji = "🥦",
      ingredients = listOf(
        RecipeIngredient("karnabahar", "Karnabahar", "1 küçük boy", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "2 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kasar", "Rende Kaşar", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Karnabaharları çiçeklerine ayırıp 7 dakika haşlayın ve fırın kabına alın.",
        "Tereyağında unu kavurup sütle beşamel sos pişirin, karnabaharların üzerine dökün.",
        "Kaşar peyniri serpip 200 derece fırında üzeri kızarana dek pişirin."
      ),
      chefTip = "Haşlarken suya bir dilim limon atmak kokuyu azaltır.",
      aiChefInsight = "Brokoli ile karıştırarak renk katabilirsiniz."
    ),

    // 31
    Recipe(
      id = "semizotu_salatasi",
      title = "Cevizli Yoğurtlu Semizotu Salatası",
      description = "Taze çıtır semizotu yaprakları, süzme yoğurt, sarımsak, ceviz içi ve sızma zeytinyağı.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 0,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 140,
      tags = listOf("Hızlı", "Vejetaryen", "Meze", "Glutensiz"),
      wikiTitle = "Semizotu_salatası",
      imageSearchQuery = "Purslane yogurt salad semizotu",
      emoji = "🥗",
      ingredients = listOf(
        RecipeIngredient("semizotu", "Taze Semizotu", "1 demet ayıklanmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş ezilmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("ceviz", "Ceviz İçi", "1 avuç iri kıyılmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Semizotlarını yıkayıp yapraklarını ayıklayın ve kurulayın.",
        "Sarımsaklı süzme yoğurtla karıştırıp tabağa alın, üzerine ceviz ve zeytinyağı gezdirin."
      ),
      chefTip = "Semizotunu bıçakla kesmek yerine elinizle koparın.",
      aiChefInsight = "Omega-3 zengini ferahlatıcı bir yaz mezesidir."
    ),

    // 32
    Recipe(
      id = "sebzeli_guvec",
      title = "Sebzeli Etli Güveç Türlü",
      description = "Kuşbaşı et, patlıcan, kabak, patates, domates ve sarımsağın güveçte ağır ağır pişmesi.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 50,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 360,
      tags = listOf("Geleneksel", "Et Yemeği", "Glutensiz"),
      wikiTitle = "Türlü",
      enWikiTitle = "Türlü",
      imageSearchQuery = "Turlu Turkish vegetable meat stew guvec",
      emoji = "🥘",
      ingredients = listOf(
        RecipeIngredient("kusbasi", "Dana Kuşbaşı", "350 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patlican", "Patlıcan", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("kabak", "Kabak", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "5 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Güvecin tabanına etleri yayın, üzerine küp doğranmış sebzeleri ve sarımsakları dizin.",
        "Salçalı tereyağlı sıcak suyu döküp kısık ateşte veya fırında etler lokum olana dek pişirin."
      ),
      chefTip = "Güvecin kapağını alüminyum folyoyla sarmak buharı tutar.",
      aiChefInsight = "Kuzu etiyle pişirildiğinde toprak kabın aroması artar."
    ),

    // 33
    Recipe(
      id = "biber_dolmasi",
      title = "Kıymalı Biber Dolması",
      description = "Dolmalık biberlerin pirinçli, kıymalı ve domatesli leziz harçla doldurulup pişirilmesi.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 320,
      tags = listOf("Geleneksel", "Et Yemeği"),
      wikiTitle = "Biber_dolması",
      enWikiTitle = "Stuffed_peppers",
      imageSearchQuery = "Biber dolmasi Turkish stuffed peppers",
      emoji = "🫑",
      ingredients = listOf(
        RecipeIngredient("dolmalik_biber", "Dolmalık Biber", "8 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "250 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pirinc", "Pirinç", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("maydanoz", "Maydanoz", "Yarım demet", true, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Biberlerin saplarını ve çekirdeklerini temizleyin.",
        "Kıyma, pirinç, soğan ve salçalı harcı karıştırıp biberlere doldurun.",
        "Tencereye dizip salçalı sıcak suyla kısık ateşte pirinçler pişene dek kaynatın."
      ),
      chefTip = "Pirinçlerin şişmesi için biberleri çok sıkı doldurmayın.",
      aiChefInsight = "Yanında taze köy yoğurduyla mükemmel gider."
    ),

    // 34
    Recipe(
      id = "tavuk_snitzel_pure",
      title = "Çıtır Tavuk Şinitzel & Patates Püresi",
      description = "Galeta ununa bulanmış çıtır tavuk fileto ve tereyağlı sütlü kadife patates püresi.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 420,
      tags = listOf("Hızlı", "Et Yemeği"),
      enWikiTitle = "Chicken_schnitzel",
      imageSearchQuery = "Chicken schnitzel mashed potatoes",
      emoji = "🍗",
      ingredients = listOf(
        RecipeIngredient("tavuk_gogsu", "Tavuk Göğsü", "3 adet ince fileto", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("galeta_unu", "Galeta Unu", "1 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("yumurta", "Yumurta", "1 adet çırpılmış", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("patates", "Patates", "3 adet haşlanmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("sut", "Süt", "Yarım çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Tavuk filetoları yumurtaya ve galeta ununa bulayıp tavada kızartın.",
        "Haşlanmış patatesleri tereyağı ve sütle pürüzsüz püre haline getirin."
      ),
      chefTip = "Tavukları streç film arasında inceltirseniz içi sulu kalır.",
      aiChefInsight = "Püreye az rende kaşar eklemek lezzeti zenginleştirir."
    ),

    // 35
    Recipe(
      id = "nohut_yemegi",
      title = "Tereyağlı Salçalı Nohut Yemeği",
      description = "Haşlanmış koçbaşı nohut, kuru soğan, biber salçası ve tereyağıyla pişen geleneksel yemek.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 310,
      tags = listOf("Ekonomik", "Vejetaryen", "Geleneksel"),
      wikiTitle = "Nohut_yahnisi",
      imageSearchQuery = "Turkish chickpea stew nohut yemegi",
      emoji = "🧆",
      ingredients = listOf(
        RecipeIngredient("nohut", "Nohut", "2 su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kimyon", "Kimyon & Pul Biber", "1'er çay kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağında soğanı kavurun, salça ve baharatları ekleyin.",
        "Nohutları ve sıcak suyu ilave edip kısık ateşte 25 dakika özleşene dek pişirin."
      ),
      chefTip = "Kimyon nohutun sindirimini kolaylaştırır.",
      aiChefInsight = "Kuşbaşı et veya sucuk ile etli versiyonu yapılabilir."
    ),

    // 36
    Recipe(
      id = "kabak_sote_yogurt",
      title = "Dereotlu Yoğurtlu Kabak Sote",
      description = "Zeytinyağında sarımsakla sotelenmiş kabaklar, süzme yoğurt ve taze dereotuyla hafif bir öğün.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 15,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 135,
      tags = listOf("Hızlı", "Düşük Kalori", "Vejetaryen"),
      imageSearchQuery = "Zucchini yogurt dip Turkish kabak",
      emoji = "🥒",
      ingredients = listOf(
        RecipeIngredient("kabak", "Kabak", "3 adet rendelenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("suzme_yogurt", "Süzme Yoğurt", "1 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("dereotu", "Dereotu", "Yarım demet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Rendelenmiş kabağın suyunu sıkıp zeytinyağında sarımsakla 7-8 dakika soteleyin.",
        "Ilıyınca sarımsaklı süzme yoğurt ve kıyılmış dereotuyla karıştırın."
      ),
      chefTip = "Kabağın suyunu iyice sıkmak sulanmasını engeller.",
      aiChefInsight = "Üzerine ceviz serpiştirerek sunabilirsiniz."
    ),

    // 37
    Recipe(
      id = "etli_kuru_fasulye",
      title = "Kuşbaşı Etli Güveç Kuru Fasulye",
      description = "Yumuşacık dana kuşbaşı etleri, salçalı koyu fasulye sosu ve tereyağlı lezzet patlaması.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 45,
      difficulty = "Orta",
      defaultServings = 4,
      caloriesPerServing = 460,
      tags = listOf("Et Yemeği", "Geleneksel"),
      imageSearchQuery = "Turkish bean stew meat guvec",
      emoji = "🍲",
      ingredients = listOf(
        RecipeIngredient("kuru_fasulye", "Kuru Fasulye", "2 su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("kusbasi", "Dana Kuşbaşı", "250 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kuşbaşı etleri suyunu çekene dek kavurun, tereyağı ve soğanı ekleyin.",
        "Salçayı kavurup haşlanmış fasulyeleri ve sıcak suyu ekleyin, kısık ateşte pişirin."
      ),
      chefTip = "Güveç tenceresinde pişirildiğinde lezzeti ikiye katlanır.",
      aiChefInsight = "Yanına pirinç pilavı ve turşu ayrılmaz üçlüdür."
    ),

    // 38
    Recipe(
      id = "izmir_kofte",
      title = "Fırında Soslu İzmir Köfte",
      description = "Parmak şeklinde yoğrulmuş köfteler, patates dilimleri, domates ve biber dilimleriyle fırın tepsisinde.",
      prepTimeMinutes = 20,
      cookTimeMinutes = 35,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 390,
      tags = listOf("Et Yemeği", "Geleneksel"),
      wikiTitle = "İzmir_köfte",
      enWikiTitle = "İzmir_köfte",
      imageSearchQuery = "Izmir kofte Turkish meatballs potatoes",
      emoji = "🍖",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "400 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patates", "Patates", "3 adet elma dilim", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet dilimlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "3 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Kıymayı soğan ve baharatla yoğurup parmak köfteler yapın.",
        "Patateslerle birlikte tepsiye dizin, salçalı sıcak sos döküp 200 derecede 35 dakika pişirin."
      ),
      chefTip = "Patatesleri önceden 5 dakika az yağda çevirirseniz yumuşacık olur.",
      aiChefInsight = "Sosuna 1 diş ezilmiş sarımsak eklemek lezzeti pekiştirir."
    ),

    // 39
    Recipe(
      id = "yesil_mercimek_eriste",
      title = "Erişteli Yeşil Mercimek Yemeği",
      description = "Demir deposu yeşil mercimek, ev yapımı erişte, soğan ve nane sosuyla zengin bir tencere yemeği.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 285,
      tags = listOf("Ekonomik", "Vejetaryen", "Şifa"),
      imageSearchQuery = "Green lentil noodle stew Turkish",
      emoji = "🥣",
      ingredients = listOf(
        RecipeIngredient("yesil_mercimek", "Yeşil Mercimek", "1.5 su bardağı haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("eriste", "Erişte", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("nane", "Kuru Nane", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağında soğanı ve salçayı kavurun.",
        "Haşlanmış yeşil mercimeği ve sıcak suyu ekleyin, erişteleri atıp 10 dakika pişirin."
      ),
      chefTip = "Erişteleri mercimek piştikten sonra atın ki hamurlaşmasın.",
      aiChefInsight = "Üzerine kızdırılmış tereyağlı nane gezdirebilirsiniz."
    ),

    // 40
    Recipe(
      id = "kasarli_sucuklu_menemen",
      title = "Kaşarlı Sucuklu Gurme Menemen",
      description = "Dilimlenmiş sucuklar, tereyağında sote biber ve domatesler, eriyen bol kaşar peyniri.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 12,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 360,
      tags = listOf("Hızlı", "Kahvaltı"),
      imageSearchQuery = "Sucuklu yumurta Turkish sausage eggs",
      emoji = "🍳",
      ingredients = listOf(
        RecipeIngredient("yumurta", "Yumurta", "3 adet", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sucuk", "Kangal Sucuk", "80 gram dilimlenmiş", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("domates", "Domates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kasar", "Kaşar Peyniri", "60 gram rende", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("tereyagi", "Tereyağı", "1 tatlı kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Tavada sucukları hafifçe çevirin, biberleri ve domatesleri ekleyin.",
        "Yumurtaları kırıp pişmeye yakın üzerine kaşar serpin ve kapağı kapatıp eritin."
      ),
      chefTip = "Sucuğun kendi yağını kullanarak hafif kalmasını sağlayabilirsiniz.",
      aiChefInsight = "Pazar kahvaltılarının en sevilen spesiyalidir."
    ),

    // 41
    Recipe(
      id = "tavuk_sote_domatesli",
      title = "Renkli Biberli Tavuk Sote",
      description = "Kuşbaşı tavuk göğsü, kapya biber, yeşil biber, domates ve sarımsakla yüksek ateşte sotelenmiş lezzet.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 290,
      tags = listOf("Hızlı", "Yüksek Protein", "Glutensiz"),
      imageSearchQuery = "Turkish chicken saute bell peppers tomatoes",
      emoji = "🍗",
      ingredients = listOf(
        RecipeIngredient("tavuk_gogsu", "Tavuk Göğsü", "400 gram küp", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("kirmizi_biber", "Kapya Biber", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sarimsak", "Sarımsak", "2 diş", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Zeytinyağı", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tavukları yüksek ateşte suyunu çekene dek soteleyin.",
        "Biberleri, sarımsağı ve domatesleri ekleyip 10 dakika kısık ateşte pişirin."
      ),
      chefTip = "Tavukları yüksek ateşte mühürlemek suyunun içinde kalmasını sağlar.",
      aiChefInsight = "Kekik ve pul biberle lezzetini taçlandırın."
    ),

    // 42
    Recipe(
      id = "zeytinyagli_kereviz",
      title = "Portakallı Zeytinyağlı Kereviz",
      description = "Havuç, patates ve taze portakal suyuyla pişen lokum kıvamında zeytinyağlı kereviz.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 160,
      tags = listOf("Zeytinyağlı", "Vegan", "Şifa"),
      wikiTitle = "Zeytinyağlı_kereviz",
      imageSearchQuery = "Zeytinyagli kereviz braised celeriac orange",
      emoji = "🥕",
      ingredients = listOf(
        RecipeIngredient("kereviz", "Kereviz", "2 adet küp doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("havuc", "Havuç", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("patates", "Patates", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "Yarım çay bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Kerevizleri kararmaması için limonlu suya koyun.",
        "Zeytinyağında soğan, havuç ve kerevizleri soteleyip portakal ve limon suyuyla 25 dakika pişirin."
      ),
      chefTip = "Kerevizin taze yeşil yapraklarını da ince kıyıp içine atın.",
      aiChefInsight = "Portakal suyu kerevizin kokusunu yumuşatır."
    ),

    // 43
    Recipe(
      id = "firin_makarna",
      title = "Fırında Beşamel Soslu Makarna",
      description = "Fırın makarna, tereyağlı akıcı beşamel sos ve nar gibi kızaran kaşar peyniri tabakası.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 30,
      difficulty = "Kolay",
      defaultServings = 5,
      caloriesPerServing = 390,
      tags = listOf("Vejetaryen", "Ekonomik", "Fırın"),
      wikiTitle = "Fırın_makarna",
      enWikiTitle = "Macaroni_and_cheese",
      imageSearchQuery = "Baked pasta bechamel cheese",
      emoji = "🍝",
      ingredients = listOf(
        RecipeIngredient("makarna", "Makarna", "1 paket haşlanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sut", "Süt", "2.5 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("un", "Un", "2 yemek kaşığı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("kasar", "Rende Kaşar", "1.5 su bardağı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Makarnayı haşlayın. Tereyağı, un ve sütle beşamel sos hazırlayın.",
        "Makarna ve sosu karıştırıp tepsiye yayın, kaşar serpip 200 derecede 30 dakika fırınlayın."
      ),
      chefTip = "Fırından çıkınca 15 dakika bekletirseniz düzgün dilimlenir.",
      aiChefInsight = "Aralara beyaz peynir de serpiştirilebilir."
    ),

    // 44
    Recipe(
      id = "lahana_sarmasi",
      title = "Geleneksel Kıymalı Lahana Sarması",
      description = "Haşlanmış beyaz lahana yapraklarına sarılan kıymalı, pirinçli, salçalı ve baharatlı harç.",
      prepTimeMinutes = 30,
      cookTimeMinutes = 40,
      difficulty = "Orta",
      defaultServings = 5,
      caloriesPerServing = 310,
      tags = listOf("Geleneksel", "Et Yemeği"),
      wikiTitle = "Lahana_sarması",
      enWikiTitle = "Cabbage_roll",
      imageSearchQuery = "Lahana sarmasi stuffed cabbage rolls",
      emoji = "🥬",
      ingredients = listOf(
        RecipeIngredient("lahana", "Beyaz Lahana", "1 adet haşlanmış yapraklar", false, IngredientCategory.SEBZE),
        RecipeIngredient("kiyma", "Dana Kıyma", "300 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("pirinc", "Pirinç", "1 çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates_salcasi", "Domates Salçası", "1.5 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tereyagi", "Tereyağı", "1.5 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Lahana yapraklarını tuzlu suda 3-4 dakika haşlayıp damarlarını kesin.",
        "Kıymalı pirinçli harçla sarıp tencereye dizin, salçalı sıcak suyla kısık ateşte pişirin."
      ),
      chefTip = "Sarmaları tencereye çok sıkı dizin.",
      aiChefInsight = "Sarımsaklı yoğurtla servis yapılması tavsiye edilir."
    ),

    // 45
    Recipe(
      id = "kiymali_ekmek_ustu",
      title = "Fırında Kıymalı Kaşarlı Ekmek",
      description = "Kavrulmuş biberli soğanlı kıyma ve eriyen kaşarın ekmek dilimleri üzerinde fırınlanması.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 10,
      difficulty = "Kolay",
      defaultServings = 3,
      caloriesPerServing = 295,
      tags = listOf("Hızlı", "Pratik", "Kahvaltı"),
      imageSearchQuery = "Baked minced meat cheese toast bread",
      emoji = "🥖",
      ingredients = listOf(
        RecipeIngredient("kiyma", "Dana Kıyma", "150 gram", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("kasar", "Rende Kaşar", "1 çay bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("biber", "Yeşil Biber", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("domates", "Domates", "1 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Kıymayı biber ve domatesle 5 dakika kavurun.",
        "Ekmek dilimlerinin üzerine yayıp kaşar serpin, 200 derece fırında 10 dakika kızartın."
      ),
      chefTip = "Bayat ekmekleri değerlendirmek için harika bir yöntemdir.",
      aiChefInsight = "Sucuk dilimleri de eklenebilir."
    ),

    // 46
    Recipe(
      id = "sehriyeli_pirinc_pilavi",
      title = "Tane Tane Tereyağlı Pirinç Pilavı",
      description = "Kavrulan tel şehriyeler, tereyağı ve baldo pirincin demlenerek piştiği Türk sofrasının temeli.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 260,
      tags = listOf("Geleneksel", "Vejetaryen", "Pilav"),
      wikiTitle = "Pirinç_pilavı",
      enWikiTitle = "Pilaf",
      imageSearchQuery = "Turkish rice pilaf sehriyeli pilav",
      emoji = "🍚",
      ingredients = listOf(
        RecipeIngredient("pirinc", "Baldo Pirinç", "2 su bardağı yıkanmış", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("sehriye", "Tel Şehriye", "Yarım çay bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "2 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sivi_yag", "Sıvı Yağ", "1 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tuz", "Tuz", "1 tatlı kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağı ve sıvı yağda şehriyeleri altın sarısı renk alana kadar kavurun.",
        "Yıkanıp süzülen pirinçleri ekleyip 3 dakika şeffaflaşana dek kavurun.",
        "Sıcak suyu verip kısık ateşte suyunu çekene kadar demleyin."
      ),
      chefTip = "Pirinçleri 15 dakika ılık tuzlu suda bekletmek nişastasını akıtır.",
      aiChefInsight = "1-2 damla limon suyu pilavın bembeyaz olmasını sağlar."
    ),

    // 47
    Recipe(
      id = "coban_salatasi",
      title = "Peynirli Geleneksel Çoban Salatası",
      description = "Küp domates, çıtır salatalık, taze yeşil biber, soğan, maydanoz, sızma zeytinyağı ve beyaz peynir.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 0,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 125,
      tags = listOf("Hızlı", "Glutensiz", "Salata"),
      wikiTitle = "Çoban_salatası",
      enWikiTitle = "Çoban_salatası",
      imageSearchQuery = "Coban salatasi Turkish shepherd salad",
      emoji = "🥗",
      ingredients = listOf(
        RecipeIngredient("domates", "Domates", "3 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("salatalik", "Salatalık", "2 adet küp", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet", false, IngredientCategory.SEBZE),
        RecipeIngredient("sogan", "Kuru Soğan", "1 adet piyazlık", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "3 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("beyaz_peynir", "Beyaz Peynir", "100 gram küp", true, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("limon", "Limon Suyu", "1 adet", false, IngredientCategory.SEBZE)
      ),
      steps = listOf(
        "Tüm sebzeleri küçük küpler halinde doğrayıp geniş kasede harmanlayın.",
        "Sızma zeytinyağı, limon suyu ve tuzu ekleyip üzerine beyaz peynir serpin."
      ),
      chefTip = "Salatayı yemeden hemen önce soslayın ki sulanmasın.",
      aiChefInsight = "Sumak serpmek soğanın acısını alır."
    ),

    // 48
    Recipe(
      id = "irmik_helvasi",
      title = "Geleneksel Tereyağlı İrmik Helvası",
      description = "Kavrulan irmik, mis kokulu tereyağı ve ılık sütün buluştuğu tane tane dökülen helva.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 310,
      tags = listOf("Tatlı", "Geleneksel", "Vejetaryen"),
      wikiTitle = "İrmik_helvası",
      enWikiTitle = "Semolina_halva",
      imageSearchQuery = "Irmik helvasi Turkish semolina halva",
      emoji = "🍨",
      ingredients = listOf(
        RecipeIngredient("irmik", "İrmik", "1.5 su bardağı", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("tereyagi", "Tereyağı", "3 yemek kaşığı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("sut", "Süt", "2 su bardağı", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("seker", "Toz Şeker", "1 su bardağı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("tarcin", "Tarçın", "1 tatlı kaşığı", true, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Tereyağında irmiği rengi koyulaşana dek kısık ateşte 15 dakika kavurun.",
        "Süt ve şekerle hazırlanan ılık şerbeti yavaşça ekleyip kapağı kapatarak demleyin."
      ),
      chefTip = "İrmiği sabırla kısık ateşte kavurmak helvanın sırrıdır.",
      aiChefInsight = "Yanında dondurma veya kaymakla mükemmel uyum yakalar."
    ),

    // 49
    Recipe(
      id = "firin_somon_patates",
      title = "Fırında Baharatlı Somon & Patates",
      description = "Zeytinyağı, sarımsak ve limonla marine edilmiş fırında somon fileto ve çıtır fırın patates.",
      prepTimeMinutes = 10,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 2,
      caloriesPerServing = 410,
      tags = listOf("Hızlı", "Balık", "Glutensiz"),
      imageSearchQuery = "Baked salmon fillet lemon potatoes",
      emoji = "🐟",
      ingredients = listOf(
        RecipeIngredient("somon", "Somon / Balık Fileto", "2 dilim", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("patates", "Patates", "2 adet ince dilim", false, IngredientCategory.SEBZE),
        RecipeIngredient("zeytinyagi", "Sızma Zeytinyağı", "2 yemek kaşığı", false, IngredientCategory.BAHARAT_SOS),
        RecipeIngredient("limon", "Limon", "1 adet dilimlenmiş", false, IngredientCategory.SEBZE),
        RecipeIngredient("kekik", "Kekik & Karabiber", "1'er çay kaşığı", false, IngredientCategory.BAHARAT_SOS)
      ),
      steps = listOf(
        "Fırın tepsisine patates dilimlerini dizin, üzerlerine somon dilimlerini yerleştirin.",
        "Zeytinyağlı limonlu sosu gezdirip 200 derecede 20 dakika fırınlayın."
      ),
      chefTip = "Balığı kurutmamak için 20 dakikadan fazla pişirmeyin.",
      aiChefInsight = "Yanına roka salatası eşlik edebilir."
    ),

    // 50
    Recipe(
      id = "pacanga_boregi",
      title = "Fırında Pastırmalı Paçanga Böreği",
      description = "Çıtır yufka içinde çemenli pastırma dilimleri, kaşar peyniri, domates ve yeşil biber harcı.",
      prepTimeMinutes = 15,
      cookTimeMinutes = 20,
      difficulty = "Kolay",
      defaultServings = 4,
      caloriesPerServing = 330,
      tags = listOf("Börek", "Et Yemeği", "Fırın"),
      wikiTitle = "Paçanga_böreği",
      imageSearchQuery = "Pacanga boregi Turkish pastry pastirma",
      emoji = "🥐",
      ingredients = listOf(
        RecipeIngredient("yufka", "Taze Yufka", "2 adet üçgen kesilmiş", false, IngredientCategory.BAKLIYAT),
        RecipeIngredient("pastirma", "Pastırma", "100 gram doğranmış", false, IngredientCategory.ET_TAVUK),
        RecipeIngredient("kasar", "Kaşar Peyniri", "100 gram rende", false, IngredientCategory.SUT_URUNLERI),
        RecipeIngredient("domates", "Domates", "1 adet küp doğranmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("biber", "Yeşil Biber", "2 adet ince kıyılmış", false, IngredientCategory.SEBZE),
        RecipeIngredient("tereyagi", "Tereyağı", "1 yemek kaşığı eritilmiş", false, IngredientCategory.SUT_URUNLERI)
      ),
      steps = listOf(
        "Yufkanın geniş kısmına pastırma, kaşar, domates ve biber karışımını koyun.",
        "Geniş sigara böreği gibi sarıp fırın tepsisine dizin, tereyağı sürüp 190 derecede 20 dakika pişirin."
      ),
      chefTip = "Fırında pişirmek yağ çekmesini önler ve hafif olmasını sağlar.",
      aiChefInsight = "Sıcak sıcak servis edildiğinde eriyen kaşar lezzeti doruğa çıkar."
    )
  )
}
