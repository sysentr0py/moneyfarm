package com.moneyfarm.ntp;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.Firebase;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import java.time.Duration;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemClockSkewReporter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ntp/SystemClockSkewReporter;", "", "<init>", "()V", "MaximumClockSkew", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "getMaximumClockSkew", "()Ljava/time/Duration;", "CurrentSystemTime", "Ljava/time/Instant;", "getCurrentSystemTime$annotations", "getCurrentSystemTime", "()Ljava/time/Instant;", "verifyAndReport", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ntp-client_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SystemClockSkewReporter {
    public static final SystemClockSkewReporter INSTANCE = new SystemClockSkewReporter();

    public static /* synthetic */ void getCurrentSystemTime$annotations() {
    }

    private SystemClockSkewReporter() {
    }

    private final Duration getMaximumClockSkew() {
        return Duration.ofHours(1L);
    }

    public final Instant getCurrentSystemTime() {
        Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue(now, "now(...)");
        return now;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object verifyAndReport(Continuation<? super Unit> continuation) {
        SystemClockSkewReporter$verifyAndReport$1 systemClockSkewReporter$verifyAndReport$1;
        int i;
        Instant instant;
        Either either;
        if (continuation instanceof SystemClockSkewReporter$verifyAndReport$1) {
            systemClockSkewReporter$verifyAndReport$1 = (SystemClockSkewReporter$verifyAndReport$1) continuation;
            if ((systemClockSkewReporter$verifyAndReport$1.label & Integer.MIN_VALUE) != 0) {
                systemClockSkewReporter$verifyAndReport$1.label -= Integer.MIN_VALUE;
                Object obj = systemClockSkewReporter$verifyAndReport$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = systemClockSkewReporter$verifyAndReport$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Instant currentSystemTime = getCurrentSystemTime();
                    SNTPClient sNTPClient = SNTPClient.INSTANCE;
                    systemClockSkewReporter$verifyAndReport$1.L$0 = currentSystemTime;
                    systemClockSkewReporter$verifyAndReport$1.label = 1;
                    Object requestNTPTime$default = SNTPClient.requestNTPTime$default(sNTPClient, 0, systemClockSkewReporter$verifyAndReport$1, 1, null);
                    if (requestNTPTime$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    instant = currentSystemTime;
                    obj = requestNTPTime$default;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    instant = (Instant) systemClockSkewReporter$verifyAndReport$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    Instant ofEpochMilli = Instant.ofEpochMilli(((NTPResponse) ((Either.Right) either).getValue()).getReceiveTime());
                    if (Duration.between(ofEpochMilli, instant).abs().compareTo(Duration.ofHours(1L)) > 0) {
                        FirebaseCrashlytics crashlytics = FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE);
                        Intrinsics.checkNotNull(ofEpochMilli);
                        crashlytics.recordException(new SkewedClockError(instant, ofEpochMilli));
                    }
                }
                return Unit.INSTANCE;
            }
        }
        systemClockSkewReporter$verifyAndReport$1 = new SystemClockSkewReporter$verifyAndReport$1(this, continuation);
        Object obj2 = systemClockSkewReporter$verifyAndReport$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = systemClockSkewReporter$verifyAndReport$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return Unit.INSTANCE;
    }
}
