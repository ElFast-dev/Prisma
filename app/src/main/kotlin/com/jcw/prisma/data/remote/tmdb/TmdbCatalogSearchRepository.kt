package com.jcw.prisma.data.remote.tmdb

import com.jcw.prisma.data.repository.LibraryRepository

/**
 * Orquesta la búsqueda remota y su persistencia antes de devolver resultados.
 * La interfaz consumirá este contrato cuando se cierre DEC-028 (comportamiento
 * de consulta y presentación de resultados).
 */
internal class TmdbCatalogSearchRepository(
    private val searchApi: TmdbSearchApi,
    private val libraryRepository: LibraryRepository
) {
    suspend fun search(
        query: String,
        page: Int = 1,
        language: String? = null
    ): TmdbSearchPage {
        val result = searchApi.searchMulti(
            query = query,
            page = page,
            language = language
        )
        libraryRepository.cacheCatalogItems(result.items)
        return result
    }
}
