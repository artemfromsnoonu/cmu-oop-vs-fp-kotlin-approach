package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TagFilterBar(vm: MerchantListViewModel) {
    val expanded = remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Filter button opens dropdown
        AssistChip(
            onClick = { expanded.value = true },
            label = { Text(text = if (vm.selectedTags.isEmpty()) "Filter by tags" else "Tags (${vm.selectedTags.size})") },
            colors = AssistChipDefaults.assistChipColors()
        )

        Spacer(modifier = Modifier.padding(4.dp))

        // Show selected tags as chips horizontally
        LazyRow(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vm.selectedTags) { tag ->
                AssistChip(
                    onClick = { vm.toggleTag(tag) },
                    label = { Text(tag) }
                )
            }
        }

        DropdownMenu(
            expanded = expanded.value,
            onDismissRequest = { expanded.value = false }
        ) {
            if (vm.tags.isEmpty()) {
                DropdownMenuItem(text = { Text("No tags") }, onClick = { })
            } else {
                // Clear item
                DropdownMenuItem(
                    text = { Text("Clear selection") },
                    onClick = {
                        vm.clearSelectedTags()
                        expanded.value = false
                    }
                )
            }

            vm.tags.forEach { tag ->
                val checked = vm.selectedTags.contains(tag)
                DropdownMenuItem(
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = checked, onCheckedChange = null)
                            Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                            Text(tag)
                        }
                    },
                    onClick = { vm.toggleTag(tag) }
                )
            }
        }
    }
}
