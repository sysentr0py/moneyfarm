package com.moneyfarm.ntp;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SkewedClockError.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ntp/SkewedClockError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "systemTime", "Ljava/time/Instant;", "serverTime", "<init>", "(Ljava/time/Instant;Ljava/time/Instant;)V", "ntp-client_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SkewedClockError extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SkewedClockError(Instant systemTime, Instant serverTime) {
        super(r0.toString());
        Intrinsics.checkNotNullParameter(systemTime, "systemTime");
        Intrinsics.checkNotNullParameter(serverTime, "serverTime");
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter withZone = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z").withZone(ZoneId.from(ZoneOffset.UTC));
        sb.append("current:" + withZone.format(systemTime));
        sb.append(" server:" + withZone.format(serverTime));
        sb.append(" diff:" + (((double) Duration.between(serverTime, systemTime).toMillis()) / 1000.0d));
    }
}
