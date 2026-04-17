package com.custompcset.finebuilder.di

import androidx.lifecycle.SavedStateHandle
import androidx.room.Room
import com.custompcset.finebuilder.data.AppDatabase
import com.custompcset.finebuilder.domain.PcBuildRepository
import com.custompcset.finebuilder.domain.model.SettingsRepository
import com.custompcset.finebuilder.viewmodel.BuildDetailsViewModel
import com.custompcset.finebuilder.viewmodel.CreateBuildViewModel
import com.custompcset.finebuilder.viewmodel.HomeViewModel
import com.custompcset.finebuilder.viewmodel.SettingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "pc_builder_db"
        ).build()
    }

    single { get<AppDatabase>().pcBuildDao() }

    single { PcBuildRepository(get()) }

    viewModel { HomeViewModel(get()) }
    viewModel { CreateBuildViewModel(get(), get()) }
    viewModel { (handle: SavedStateHandle) ->
        BuildDetailsViewModel(get(), handle)
    }

    single { SettingsRepository(get()) }
    viewModel { SettingsViewModel(get()) }
}