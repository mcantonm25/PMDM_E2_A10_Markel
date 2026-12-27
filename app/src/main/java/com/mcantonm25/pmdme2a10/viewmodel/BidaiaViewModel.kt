package com.mcantonm25.pmdme2a10.viewmodel

import androidx.lifecycle.ViewModel
import com.mcantonm25.pmdme2a10.model.Bidaia
import com.mcantonm25.pmdme2a10.model.HasierakoBidaiak
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BidaiaViewModel : ViewModel() {
    private val _bidaiak = MutableStateFlow(HasierakoBidaiak.bidaiak)
    val bidaiak: StateFlow<List<Bidaia>> = _bidaiak.asStateFlow()
    private var nextId: Int = (HasierakoBidaiak.bidaiak.maxOfOrNull { it.id } ?: 0) + 1

    fun gehituBidaia(bidaia: Bidaia) {
        if (bidaia.helmuga.isBlank() || bidaia.herrialdea.isBlank() || bidaia.iraupenaEgunak <= 0) {
            return
        }
        val bidaiaConId = if (bidaia.id == 0) bidaia.copy(id = nextId++) else bidaia
        _bidaiak.update { actual -> actual + bidaiaConId }
    }

    fun ezabatuBidaia(bidaiaId: Int) {
        _bidaiak.update { actual -> actual.filterNot { it.id == bidaiaId } }
    }
}