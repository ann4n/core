// Fork only: Remove vocals. Media3ServiceModule's resolver calls this with one line.
package com.maxrave.media3.di

import androidx.core.net.toUri
import androidx.media3.common.C
import androidx.media3.datasource.DataSpec
import com.maxrave.common.MERGING_DATA_TYPE
import com.maxrave.domain.data.player.InstrumentalRegistry
import java.io.File

/**
 * A song switched to its instrumental plays the cached file instead of any stream. Its length is
 * left unset, which is what makes both caches pass it straight through to FileDataSource
 * (FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS, in provideCacheDataSource): every other branch of
 * the resolver subranges, so only this one reaches the caches unset. Without that, the file would
 * be stored again in playerCache under the song's own key. Null when the song plays as usual.
 */
internal fun instrumentalDataSpec(
    mediaId: String,
    dataSpec: DataSpec,
): DataSpec? {
    if (mediaId.startsWith(MERGING_DATA_TYPE.VIDEO)) return null
    val path = InstrumentalRegistry.pathFor(mediaId) ?: return null
    return dataSpec
        .buildUpon()
        .setUri(File(path).toUri())
        .setLength(C.LENGTH_UNSET.toLong())
        .build()
}
