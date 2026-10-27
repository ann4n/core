// Fork only: Remove vocals. RepositoryModule pulls this in with one line, so the fork stays
// out of upstream's own module list.
package com.maxrave.data.di

import com.maxrave.data.io.fileDir
import com.maxrave.data.repository.InstrumentalRepositoryImpl
import com.maxrave.domain.repository.InstrumentalRepository
import org.koin.dsl.module
import org.simpmusic.aiservice.VocalRemover

val instrumentalModule =
    module {
        // Lazy: nothing needs it until someone asks for an instrumental.
        single<InstrumentalRepository> {
            InstrumentalRepositoryImpl(get(), get(), get(), VocalRemover(), "${fileDir()}/instrumental")
        }
    }
