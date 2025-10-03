package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.snoonu.merchantlistcmpswift.domain.MerchantModel
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MerchantCard(merchant: MerchantModel, onClick: (MerchantModel) -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(merchant) }
    ) {
        Column {
            KamelImage(
                resource = asyncPainterResource(data = merchant.logo),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop,
                onLoading = {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                },
                onFailure = { exception ->
                    Box(
                        modifier = Modifier.fillMaxWidth().height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Image failed to load")
                    }
                    exception.printStackTrace()
                }
            )
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = merchant.name,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Image(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Rating",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = merchant.rating.toString())
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = merchant.tags.joinToString(" • "))
                }
            }
        }
    }
}

@Preview
@Composable
fun MerchantCardPreview() {
    val sampleMerchant = MerchantModel(
        id = 1,
        name = "Sample Merchant",
        logo = "https://images.snoonu.com/brand/2024-05/a4bbbdc4-8859-4d9e-bdf5-212f0836b67c_output.png?format=webp&width=1024",
        tags = listOf("Tag1", "Tag2", "Tag3"),
        rating = 4.5
    )
    MerchantCard(merchant = sampleMerchant)
}


