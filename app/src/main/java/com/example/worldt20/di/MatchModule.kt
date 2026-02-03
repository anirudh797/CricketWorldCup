package com.example.worldt20.di

import com.example.worldt20.data.repository.TeamsRepository
import com.example.worldt20.domain.usecases.DetermineWinnerUseCase
import com.example.worldt20.domain.usecases.GetTeamsUseCase
import com.example.worldt20.domain.usecases.SimulateBallUseCase
import com.example.worldt20.ui.viewmodel.TeamsListViewModel
import com.example.worldt20.ui.viewmodel.MatchViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val matchModule = module {
    single { TeamsRepository(androidContext()) }
    single { GetTeamsUseCase(get()) }
    single { SimulateBallUseCase() }
    single { DetermineWinnerUseCase() }
    viewModel<TeamsListViewModel> { TeamsListViewModel() }
    viewModel<MatchViewModel> { MatchViewModel() }
}
