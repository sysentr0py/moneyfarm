package com.moneyfarm.ntp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import arrow.core.Either;
import io.sentry.ProfilingTraceData;
import io.sentry.logger.LoggerBatchProcessor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SNTPClient.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ntp/SNTPClient;", "", "<init>", "()V", "TRANSMIT_TIME_OFFSET", "", "NTP_PACKET_SIZE", "NTP_PORT", "NTP_MODE_CLIENT", "NTP_VERSION", "OFFSET_1900_TO_1970", "", "NTP_SERVER_ADDRESS", "", "requestNTPTime", "Larrow/core/Either;", "", "Lcom/moneyfarm/ntp/NTPResponse;", ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeTimeStamp", "", "buffer", "", TypedValues.CycleType.S_WAVE_OFFSET, "time", "ntp-client_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SNTPClient {
    public static final SNTPClient INSTANCE = new SNTPClient();
    private static final int NTP_MODE_CLIENT = 3;
    private static final int NTP_PACKET_SIZE = 48;
    private static final int NTP_PORT = 123;
    private static final String NTP_SERVER_ADDRESS = "time.google.com";
    private static final int NTP_VERSION = 3;
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int TRANSMIT_TIME_OFFSET = 40;

    private SNTPClient() {
    }

    public static /* synthetic */ Object requestNTPTime$default(SNTPClient sNTPClient, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = LoggerBatchProcessor.FLUSH_AFTER_MS;
        }
        return sNTPClient.requestNTPTime(i, continuation);
    }

    public final Object requestNTPTime(int i, Continuation<? super Either<? extends Throwable, NTPResponse>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SNTPClient$requestNTPTime$2(i, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeTimeStamp(byte[] buffer, int offset, long time) {
        long j = time / 1000;
        long j2 = time - (j * 1000);
        long j3 = j + OFFSET_1900_TO_1970;
        buffer[offset] = (byte) (j3 >> 24);
        buffer[offset + 1] = (byte) (j3 >> 16);
        buffer[offset + 2] = (byte) (j3 >> 8);
        buffer[offset + 3] = (byte) j3;
        long j4 = (j2 * 4294967296L) / 1000;
        buffer[offset + 4] = (byte) (j4 >> 24);
        buffer[offset + 5] = (byte) (j4 >> 16);
        buffer[offset + 6] = (byte) (j4 >> 8);
        buffer[offset + 7] = (byte) (Math.random() * 255.0d);
    }
}
