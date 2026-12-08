package dev.elfast.prisma.data

import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.PersonCredit

object DemoCatalog {
    val items = listOf(
        MediaItem(
            id = "noche-sin-paz", type = MediaType.MOVIE, title = "Noche sin paz", originalTitle = "Violent Night",
            releaseDate = "2 Dec 2022", countryCode = "US", runtime = "1h 52m",
            genres = listOf("Acción", "Comedia", "Suspense"), status = "Estrenada",
            overview = "Durante Nochebuena, una familia adinerada es tomada como rehén. Un Papá Noel inesperado tendrá que enfrentarse a los criminales para intentar salvar la noche.",
            palette = listOf(0xFF8F302C, 0xFF263B31, 0xFF101714),
            people = listOf(PersonCredit("David Harbour", "Santa Claus", "DH"), PersonCredit("John Leguizamo", "Scrooge", "JL")),
            recommendationIds = listOf("whiplash", "prestige")
        ),
        MediaItem(
            id = "dune-2", type = MediaType.MOVIE, title = "Dune: Parte dos", originalTitle = "Dune: Part Two",
            releaseDate = "1 Mar 2024", countryCode = "US", runtime = "2h 46m",
            genres = listOf("Ciencia ficción", "Aventura", "Drama"), status = "Estrenada",
            overview = "Paul Atreides se une a Chani y a los Fremen mientras busca venganza contra quienes destruyeron a su familia. Su destino lo lleva a enfrentarse a decisiones capaces de cambiar el universo conocido.",
            palette = listOf(0xFF9B6A42, 0xFF263C56, 0xFF0D1724), collection = "Dune",
            people = listOf(PersonCredit("Timothée Chalamet", "Paul Atreides", "TC"), PersonCredit("Zendaya", "Chani", "Z"), PersonCredit("Rebecca Ferguson", "Lady Jessica", "RF"), PersonCredit("Javier Bardem", "Stilgar", "JB")),
            recommendationIds = listOf("arrival", "blade-runner", "interstellar")
        ),
        MediaItem(
            id = "arrival", type = MediaType.MOVIE, title = "La llegada", originalTitle = "Arrival",
            releaseDate = "11 Nov 2016", countryCode = "US", runtime = "1h 56m",
            genres = listOf("Ciencia ficción", "Drama", "Misterio"), status = "Estrenada",
            overview = "Cuando misteriosas naves llegan a la Tierra, una lingüista es reclutada para intentar comunicarse con sus ocupantes y descubrir qué buscan.",
            palette = listOf(0xFF647B88, 0xFF253D48, 0xFF101C25),
            people = listOf(PersonCredit("Amy Adams", "Louise Banks", "AA"), PersonCredit("Jeremy Renner", "Ian Donnelly", "JR"), PersonCredit("Forest Whitaker", "Coronel Weber", "FW")),
            recommendationIds = listOf("dune-2", "blade-runner", "prestige")
        ),
        MediaItem(
            id = "blade-runner", type = MediaType.MOVIE, title = "Blade Runner 2049", originalTitle = "Blade Runner 2049",
            releaseDate = "6 Oct 2017", countryCode = "US", runtime = "2h 44m",
            genres = listOf("Ciencia ficción", "Drama", "Misterio"), status = "Estrenada",
            overview = "Un nuevo blade runner descubre un secreto enterrado durante décadas que amenaza con desestabilizar lo que queda de la sociedad.",
            palette = listOf(0xFFB76D43, 0xFF56415A, 0xFF121923),
            people = listOf(PersonCredit("Ryan Gosling", "K", "RG"), PersonCredit("Harrison Ford", "Rick Deckard", "HF"), PersonCredit("Ana de Armas", "Joi", "AA")),
            recommendationIds = listOf("arrival", "dune-2", "interstellar")
        ),
        MediaItem(
            id = "interstellar", type = MediaType.MOVIE, title = "Interestelar", originalTitle = "Interstellar",
            releaseDate = "7 Nov 2014", countryCode = "US", runtime = "2h 49m",
            genres = listOf("Ciencia ficción", "Drama", "Aventura"), status = "Estrenada",
            overview = "Un grupo de exploradores emprende un viaje más allá de esta galaxia para descubrir si la humanidad tiene futuro entre las estrellas.",
            palette = listOf(0xFF6C7888, 0xFF273747, 0xFF0B111A),
            people = listOf(PersonCredit("Matthew McConaughey", "Cooper", "MM"), PersonCredit("Anne Hathaway", "Brand", "AH"), PersonCredit("Jessica Chastain", "Murph", "JC")),
            recommendationIds = listOf("dune-2", "arrival", "blade-runner")
        ),
        MediaItem(
            id = "prestige", type = MediaType.MOVIE, title = "El gran truco", originalTitle = "The Prestige",
            releaseDate = "20 Oct 2006", countryCode = "US", runtime = "2h 10m",
            genres = listOf("Drama", "Misterio", "Suspense"), status = "Estrenada",
            overview = "Dos ilusionistas rivales llevan su obsesión por superar al otro hasta consecuencias cada vez más oscuras.",
            palette = listOf(0xFF70533D, 0xFF302B35, 0xFF11131A),
            people = listOf(PersonCredit("Hugh Jackman", "Robert Angier", "HJ"), PersonCredit("Christian Bale", "Alfred Borden", "CB"), PersonCredit("Scarlett Johansson", "Olivia Wenscombe", "SJ")),
            recommendationIds = listOf("arrival", "blade-runner", "parasite")
        ),
        MediaItem(
            id = "parasite", type = MediaType.MOVIE, title = "Parásitos", originalTitle = "기생충",
            releaseDate = "30 May 2019", countryCode = "KR", runtime = "2h 12m",
            genres = listOf("Drama", "Suspense", "Comedia"), status = "Estrenada",
            overview = "La vida de dos familias de mundos opuestos se entrelaza en una historia de ambición, desigualdad y giros inesperados.",
            palette = listOf(0xFF8A9471, 0xFF414F43, 0xFF161C1B),
            people = listOf(PersonCredit("Song Kang-ho", "Kim Ki-taek", "SK"), PersonCredit("Cho Yeo-jeong", "Park Yeon-kyo", "CY"), PersonCredit("Choi Woo-shik", "Kim Ki-woo", "CW")),
            recommendationIds = listOf("prestige", "arrival", "whiplash")
        ),
        MediaItem(
            id = "whiplash", type = MediaType.MOVIE, title = "Whiplash", originalTitle = "Whiplash",
            releaseDate = "10 Oct 2014", countryCode = "US", runtime = "1h 47m",
            genres = listOf("Drama", "Música"), status = "Estrenada",
            overview = "Un joven baterista se enfrenta a un instructor cuya exigencia extrema desafía los límites de la ambición y el talento.",
            palette = listOf(0xFF9C5E32, 0xFF3D2023, 0xFF0F1219),
            people = listOf(PersonCredit("Miles Teller", "Andrew Neiman", "MT"), PersonCredit("J. K. Simmons", "Terence Fletcher", "JS")),
            recommendationIds = listOf("prestige", "parasite", "arrival")
        ),
        MediaItem(
            id = "slow-horses", type = MediaType.TV, title = "Caballos lentos", originalTitle = "Slow Horses",
            releaseDate = "1 Apr 2022", countryCode = "GB", runtime = "45m por episodio",
            genres = listOf("Drama", "Suspense"), status = "En emisión",
            overview = "Un equipo de agentes relegados a una oficina olvidada del servicio secreto se ve envuelto en operaciones de alto riesgo.",
            palette = listOf(0xFF52645F, 0xFF273D42, 0xFF101719),
            people = listOf(PersonCredit("Gary Oldman", "Jackson Lamb", "GO"), PersonCredit("Jack Lowden", "River Cartwright", "JL")),
            recommendationIds = listOf("severance", "dark")
        ),
        MediaItem(
            id = "severance", type = MediaType.TV, title = "Separación", originalTitle = "Severance",
            releaseDate = "18 Feb 2022", countryCode = "US", runtime = "50m por episodio",
            genres = listOf("Ciencia ficción", "Drama", "Misterio"), status = "En emisión",
            overview = "Un grupo de empleados participa en un procedimiento que separa quirúrgicamente sus recuerdos laborales de sus vidas personales.",
            palette = listOf(0xFF7391A5, 0xFF344B5B, 0xFF101820),
            people = listOf(PersonCredit("Adam Scott", "Mark Scout", "AS"), PersonCredit("Britt Lower", "Helly R.", "BL")),
            recommendationIds = listOf("slow-horses", "dark")
        ),
        MediaItem(
            id = "dark", type = MediaType.TV, title = "Dark", originalTitle = "Dark",
            releaseDate = "1 Dec 2017", countryCode = "DE", runtime = "55m por episodio",
            genres = listOf("Ciencia ficción", "Drama", "Misterio"), status = "Finalizada",
            overview = "La desaparición de un niño desencadena una compleja búsqueda que revela secretos entre varias generaciones de cuatro familias.",
            palette = listOf(0xFF59677D, 0xFF2A3448, 0xFF0D111B),
            people = listOf(PersonCredit("Louis Hofmann", "Jonas Kahnwald", "LH"), PersonCredit("Lisa Vicari", "Martha Nielsen", "LV")),
            recommendationIds = listOf("severance", "slow-horses")
        )
    )

    fun find(id: String?): MediaItem? = items.firstOrNull { it.id == id }
    fun recommendations(item: MediaItem): List<MediaItem> = item.recommendationIds.mapNotNull(::find).filter { it.type == item.type }
}
