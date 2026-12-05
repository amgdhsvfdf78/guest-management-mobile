package ru.nto.guestmanagement.mobile.task.a2
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.data.TimeProvider
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.ui.PassQr
import ru.nto.guestmanagement.mobile.ui.TestIds
import ru.nto.guestmanagement.mobile.ui.statusColor

@Composable
fun PassAccessPanel(data: PassData, timeProvider: TimeProvider, modifier: Modifier = Modifier) {
    val now = timeProvider.now()
    val status = calculatePassStatus(
        pass = data.pass,
        scans = data.scans,
        now = now
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StatusLabel(
            status = status,
            modifier = Modifier.testTag(TestIds.PASS_STATUS)
        )

        if (status == PassStatus.ACTIVE) {
            PassQr(
                content = data.pass.qrCode,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .testTag(TestIds.PASS_QR)
            )

        } else {
            Text(
                text = "QR-код недоступен",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .testTag(TestIds.PASS_QR_HIDDEN)
            )
        }
    }
}

@Composable
private fun StatusLabel(
    status: PassStatus,
    modifier: Modifier = Modifier
) {
    val text = when (status) {
        PassStatus.ACTIVE -> "Активен"
        PassStatus.NOT_STARTED -> "Ещё не действует"
        PassStatus.EXPIRED -> "Истёк"
        PassStatus.EXHAUSTED -> "Лимит проходов исчерпан"
        PassStatus.BLOCKED -> "Заблокирован"
    }

    val color = when (status) {
        PassStatus.ACTIVE -> R.color.status_active
        PassStatus.NOT_STARTED -> R.color.status_not_started
        PassStatus.EXPIRED -> R.color.status_expired
        PassStatus.EXHAUSTED -> R.color.status_exhausted
        PassStatus.BLOCKED -> R.color.status_blocked
    }

    Text(
        text = text,
        color = colorResource(color),
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier.statusColor(colorResource(color))
    )
}