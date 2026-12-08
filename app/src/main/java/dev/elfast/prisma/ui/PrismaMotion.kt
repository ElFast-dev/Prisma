package dev.elfast.prisma.ui

/**
 * Shared motion timings for Prisma.
 *
 * Short transitions confirm small control changes. Route transitions are slightly
 * longer and directional. Content expansion is calm and does not bounce.
 */
object PrismaMotion {
    const val ControlMillis = 160
    const val RouteEnterMillis = 220
    const val RouteExitMillis = 140
    const val ContentMillis = 210
    const val ItemFadeMillis = 140
}
