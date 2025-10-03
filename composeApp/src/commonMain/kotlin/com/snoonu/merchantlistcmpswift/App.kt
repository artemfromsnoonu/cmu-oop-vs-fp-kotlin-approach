package com.snoonu.merchantlistcmpswift

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.snoonu.merchantlistcmpswift.domain.MerchantModel
import com.snoonu.merchantlistcmpswift.ui.MerchantCard
import com.snoonu.merchantlistcmpswift.ui.MerchantListViewModel
import com.snoonu.merchantlistcmpswift.ui.TagFilterBar
import com.snoonu.merchantlistcmpswift.ui.rememberMerchantListViewModel
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        val vm: MerchantListViewModel = rememberMerchantListViewModel()
        val merchants: SnapshotStateList<MerchantModel> = vm.merchants
        val snackbarHostState = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .systemBarsPadding()
            ) {
                TagFilterBar(vm)
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    items(merchants) { merchant ->
                        MerchantCard(merchant = merchant) { clicked ->
                            scope.launch {
                                snackbarHostState.showSnackbar(clicked.name)
                            }
                        }
                    }
                }
            }
        }
    }
}