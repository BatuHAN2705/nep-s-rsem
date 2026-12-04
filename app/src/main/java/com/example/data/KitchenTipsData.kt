package com.example.data

data class KitchenTip(
  val id: String,
  val emoji: String,
  val title: String,
  val content: String,
  val category: String,
  val relatedIngredient: String? = null
)

object KitchenTipsData {
  val allTips: List<KitchenTip> = listOf(
    KitchenTip(
      id = "tip_1",
      emoji = "🥬",
      title = "Yeşillikleri 2 Kat Uzun Saklama",
      content = "Maydanoz, nane ve dereotunu nemli bir havlu kağıda sarıp buzdolabı kabında saklarsanız iki haftaya kadar taptaze kalır.",
      category = "Tazelik Sırrı",
      relatedIngredient = "Maydanoz"
    ),
    KitchenTip(
      id = "tip_2",
      emoji = "🥖",
      title = "Bayat Ekmekleri Değerlendirme",
      content = "Küp küp doğrayıp zeytinyağı ve kekikle fırınlayarak çorbalara çıtır kruton yapabilir veya rondodan geçirip köfte harcı hazırlayabilirsiniz.",
      category = "Sıfır İsraf",
      relatedIngredient = "Ekmek"
    ),
    KitchenTip(
      id = "tip_3",
      emoji = "🍅",
      title = "Salça Küflenmesine Karşı Basit Çözüm",
      content = "Açtığınız salça kavanozunun üzerine 1 tatlı kaşığı zeytinyağı gezdirerek hava temasını kesebilir ve haftalarca bozulmadan koruyabilirsiniz.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Salça"
    ),
    KitchenTip(
      id = "tip_4",
      emoji = "🥔",
      title = "Patates ve Soğanı Asla Yan Yana Koymayın",
      content = "Soğanın salgıladığı doğal gaz patatesin erkenden filizlenip çürümesine yol açar. İkisini mutlaka ayrı, serin ve karanlık sepetlerde saklayın.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Patates"
    ),
    KitchenTip(
      id = "tip_5",
      emoji = "🍋",
      title = "Yarım Limonun Kurumasını Önleme",
      content = "Yarısını kullandığınız limonu kesik yüzeyi tabağa gelecek şekilde koyup tabağa 2 damla su damlatırsanız buzdolabında kurumaz.",
      category = "Tazelik Sırrı",
      relatedIngredient = "Limon"
    ),
    KitchenTip(
      id = "tip_6",
      emoji = "🌾",
      title = "Pirinç ve Bakliyatı Böcekten Koruma",
      content = "Pirinç, bulgur veya mercimek kavanozunun içine 1-2 adet defne yaprağı veya kurutulmuş acı biber atarak böceklenmeyi tamamen önleyin.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Pirinç"
    ),
    KitchenTip(
      id = "tip_7",
      emoji = "🍲",
      title = "Fazla Tuzu Alan Çiğ Patates",
      content = "Yemeğiniz veya çorbanız fazla tuzlu olduysa, içine soyulmuş 1 adet çiğ patates atıp 10 dakika kaynatın; fazla tuzu sünger gibi çeker.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Patates"
    ),
    KitchenTip(
      id = "tip_8",
      emoji = "🍌",
      title = "Kararan Muzları Asla Çöpe Atmayın",
      content = "Kabuğu kararan muzlar en tatlı dönemindedir. Dilimleyip buzdolabı poşetinde dondurun; pancake, kek veya serinletici smoothie yapın.",
      category = "Sıfır İsraf",
      relatedIngredient = "Muz"
    ),
    KitchenTip(
      id = "tip_9",
      emoji = "🥛",
      title = "Ekşiyen Sütten Doğal Taze Lor",
      content = "Son kullanma tarihi yaklaşan veya hafif ekşiyen sütü atmayın; kaynatıp içine birkaç damla limon suyu sıkın, süzüp taze çökelek elde edin.",
      category = "Sıfır İsraf",
      relatedIngredient = "Süt"
    ),
    KitchenTip(
      id = "tip_10",
      emoji = "🥚",
      title = "10 Saniyede Yumurta Tazelik Testi",
      content = "Yumurtayı su dolu bir kaba bırakın; dibe yatay yatarsa tazedir. Dibe dik durursa yakında tüketin, suyun yüzeyine çıkarsa bozulmuştur.",
      category = "Tazelik Sırrı",
      relatedIngredient = "Yumurta"
    ),
    KitchenTip(
      id = "tip_11",
      emoji = "🧀",
      title = "Peynirin Kurumasını Önleme",
      content = "Beyaz peynirin sertleşmesini önlemek için saklama kabına az miktarda ılık tuzlu su koyun; ilk günkü yumuşaklığını korur.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Beyaz Peynir"
    ),
    KitchenTip(
      id = "tip_12",
      emoji = "💧",
      title = "Haşlama Suları Sıvı Altındır",
      content = "Makarna ve sebze haşlama sularını lavaboya dökmeyin; zengin nişasta ve vitamin içerir. Çorba ve soslara kadife gibi kıvam verir.",
      category = "Sıfır İsraf",
      relatedIngredient = "Makarna"
    ),
    KitchenTip(
      id = "tip_13",
      emoji = "🌿",
      title = "Taze Baharatları Yağda Dondurma",
      content = "Kalan taze biberiye, kekik veya fesleğenleri buz kalıplarına doğrayıp üzerine zeytinyağı doldurarak dondurun; yemeklere lezzet küpü olur.",
      category = "Sıfır İsraf",
      relatedIngredient = "Fesleğen"
    ),
    KitchenTip(
      id = "tip_14",
      emoji = "🧅",
      title = "Soğan Doğrarken Ağlamaya Son",
      content = "Doğramadan önce soğanı 10 dakika buzdolabında bekletmek kükürt salınımını yavaşlatır; göz yakmasını önemli ölçüde azaltır.",
      category = "Mutfak Kolaylığı",
      relatedIngredient = "Kuru Soğan"
    ),
    KitchenTip(
      id = "tip_15",
      emoji = "🥣",
      title = "Yoğurdun Erken Ekşimesini Önleme",
      content = "Yoğurdu her zaman temiz tahta veya plastik kaşıkla alın; metal kaşık bakteri dengesini bozup yoğurdun erkenden ekşimesine sebep olur.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Yoğurt"
    ),
    KitchenTip(
      id = "tip_16",
      emoji = "🧄",
      title = "Sarımsak Kabuğunu Saniyede Soyma",
      content = "Sarımsak dişini kesme tahtasına koyun ve geniş bir bıçağın düz yüzeyiyle hafifçe bastırın; kabuk anında kendiliğinden ayrılır.",
      category = "Mutfak Kolaylığı",
      relatedIngredient = "Sarımsak"
    ),
    KitchenTip(
      id = "tip_17",
      emoji = "🥩",
      title = "Lokum Gibi Yumuşak Et Pişirme",
      content = "Kırmızı eti pişirmeden yarım saat önce biraz zeytinyağı ve rendelenmiş soğan suyu ile ovun; etin lifleri gevşeyip lokum gibi yumuşar.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Kuşbaşı Et"
    ),
    KitchenTip(
      id = "tip_18",
      emoji = "🍊",
      title = "Portakal & Limon Kabukları",
      content = "Narenciye kabuklarını atmadan önce rendeleyip küçük bir kavanozda toz şeker veya zeytinyağı ile saklayın; kek ve tatlılara muhteşem koku katar.",
      category = "Sıfır İsraf",
      relatedIngredient = "Portakal"
    ),
    KitchenTip(
      id = "tip_19",
      emoji = "🍗",
      title = "Ev Yapımı Doğal Tavuk Bulyon",
      content = "Haşladığınız tavuğun suyunu süzüp buz kalıplarına dökün; pilav ve çorbalarınızda hazır bulyon yerine katkısız doğal lezzet kullanın.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Tavuk Göğsü"
    ),
    KitchenTip(
      id = "tip_20",
      emoji = "🥐",
      title = "Çıtır Çıtır Börek Sırrı",
      content = "Börek sosunun içine 1 yemek kaşığı sirke veya maden suyu ekleyin; böreğiniz fırından çıktığında nar gibi kızarır ve çıtır çıtır kabarır.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Yufka"
    ),
    KitchenTip(
      id = "tip_21",
      emoji = "🍅",
      title = "Domatesleri Asla Buzdolabına Koymayın",
      content = "Domates 12 derecenin altında lezzet moleküllerini kaybedip unsu bir kıvam alır. Oda sıcaklığında, sapı aşağı bakacak şekilde saklayın.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Domates"
    ),
    KitchenTip(
      id = "tip_22",
      emoji = "🍚",
      title = "Tane Tane Pilavın Püf Noktası",
      content = "Pirinçleri kavururken içine 2-3 damla limon suyu sıkın; limon pirinçlerin bembeyaz ve tane tane kalmasını sağlar.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Pirinç"
    ),
    KitchenTip(
      id = "tip_23",
      emoji = "🥕",
      title = "Pörsüyen Havuçları Canlandırma",
      content = "Yumuşayıp elastikleşen havuç ve kerevizleri buzlu su dolu bir kapta 20 dakika bekletin; tekrar çıtır ve taze hallerine dönecektir.",
      category = "Sıfır İsraf",
      relatedIngredient = "Havuç"
    ),
    KitchenTip(
      id = "tip_24",
      emoji = "🍄",
      title = "Mantarları Asla Suda Yıkamayın",
      content = "Mantarlar sünger yapılıdır, suyu hemen içine çeker ve pişerken sulanıp kararır. Nemli bir mutfak bezi veya fırçayla silerek temizleyin.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Mantar"
    ),
    KitchenTip(
      id = "tip_25",
      emoji = "🫕",
      title = "Yoğurtlu Çorbanın Kesilmesini Önleme",
      content = "Terbiyeyi tencereye eklemeden önce, kaynayan çorba suyundan 2 kepçe alıp terbiyeye yavaşça ekleyin; ılık hale getirip sonra tencereye dökün.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Yoğurt"
    ),
    KitchenTip(
      id = "tip_26",
      emoji = "🍯",
      title = "Kristalleşen Balı Kurtarma",
      content = "Şekerlenen gerçek bal bozulmaz. Bal kavanozunu ılık su dolu bir kabın içine (benmari usulü) oturtarak birkaç dakikada eski akışkanlığına getirin.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Bal"
    ),
    KitchenTip(
      id = "tip_27",
      emoji = "🍳",
      title = "Tavadaki Yağın Sıçramasını Önleme",
      content = "Kızgın yağa sebze veya et atmadan önce tavanın kenarına bir tutam tuz serpin; yağın dışarı sıçramasını büyük ölçüde engeller.",
      category = "Mutfak Kolaylığı",
      relatedIngredient = "Sıvı Yağ"
    ),
    KitchenTip(
      id = "tip_28",
      emoji = "🧊",
      title = "Yemeğin Fazla Yağını Buzla Alma",
      content = "Çorba veya sulu yemeğin yüzeyindeki fazla yağı almak için, bir kepçenin içine buz koyup yemeğin yüzeyinde gezdirin; yağ donup kepçeye yapışır.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Tereyağı"
    ),
    KitchenTip(
      id = "tip_29",
      emoji = "🫘",
      title = "Kuru Baklagillerin Gazını Alma",
      content = "Kuru fasulye veya nohut haşlarken yüzeye çıkan beyaz köpükleri mutlaka kepçeyle alın ve pişirme aşamasında bir fiske kimyon ekleyin.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Kuru Fasulye"
    ),
    KitchenTip(
      id = "tip_30",
      emoji = "☕",
      title = "Kahve Telvesi ile Buzdolabı Kokularına Son",
      content = "İçtiğiniz Türk kahvesinin telvesini küçük bir kaseye koyup buzdolabına yerleştirin; balık, soğan ve peynir kokularını tamamen hapseder.",
      category = "Sıfır İsraf",
      relatedIngredient = "Türk Kahvesi"
    ),
    KitchenTip(
      id = "tip_31",
      emoji = "🫒",
      title = "Kuruyan Zeytinleri Parlatma",
      content = "Buzdolabında kuruyup büzüşen zeytinlerin üzerine 1 çay kaşığı limon suyu ve biraz zeytinyağı gezdirip karıştırın; canlanıp pırıl pırıl olur.",
      category = "Tazelik Sırrı",
      relatedIngredient = "Zeytin"
    ),
    KitchenTip(
      id = "tip_32",
      emoji = "🧆",
      title = "Tohum Baharatları Canlandırma",
      content = "Kimyon, kişniş veya hardal tohumlarını yemeğe katmadan önce yağsız tavada 30 saniye hafifçe çevirin; aroması ve kokusu katlanarak açığa çıkar.",
      category = "Lezzet Tüyosu",
      relatedIngredient = "Kimyon"
    ),
    KitchenTip(
      id = "tip_33",
      emoji = "🌯",
      title = "Kurumuş Lavaş ve Yufkaları Yumuşatma",
      content = "Açıkta kalıp sertleşen lavaşların üzerine elinizle hafifçe su serpin ve kuru sıcak tavada 20 saniye ısıtın; ilk günkü gibi yumuşar.",
      category = "Sıfır İsraf",
      relatedIngredient = "Lavaş"
    ),
    KitchenTip(
      id = "tip_34",
      emoji = "🥒",
      title = "Salatalığın Acılığını Alma",
      content = "Salatalığın baş kısmını kesip kesilen yüzeyi gövdeye sürterek dairesel hareketler yapın; çıkan beyaz köpük acılığı dışarı atacaktır.",
      category = "Mutfak Kolaylığı",
      relatedIngredient = "Salatalık"
    ),
    KitchenTip(
      id = "tip_35",
      emoji = "🍏",
      title = "Elma ile Patatesin Çimlenmesini Önleme",
      content = "Patates çuvalının içine 1 adet yeşil elma koyun. Elmanın salgıladığı doğal etilen gazı, patateslerin çimlenmesini haftalarca erteler.",
      category = "Dolap Yönetimi",
      relatedIngredient = "Patates"
    )
  )
}
