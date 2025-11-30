package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: UpdateRecurringPaymentOrderMainSideEffect.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect;", "", "Result", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect$Result;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface UpdateRecurringPaymentOrderMainSideEffect {

    /* compiled from: UpdateRecurringPaymentOrderMainSideEffect.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect$Result;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect;", "success", "", "constructor-impl", "(Z)Z", "getSuccess", "()Z", "equals", Request.JsonKeys.OTHER, "", "equals-impl", "(ZLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Z)I", "toString", "", "toString-impl", "(Z)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class Result implements UpdateRecurringPaymentOrderMainSideEffect {
        private final boolean success;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Result m18274boximpl(boolean z) {
            return new Result(z);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static boolean m18275constructorimpl(boolean z) {
            return z;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m18276equalsimpl(boolean z, Object obj) {
            return (obj instanceof Result) && z == ((Result) obj).m18280unboximpl();
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m18277equalsimpl0(boolean z, boolean z2) {
            return z == z2;
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m18278hashCodeimpl(boolean z) {
            return Boolean.hashCode(z);
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m18279toStringimpl(boolean z) {
            return "Result(success=" + z + ")";
        }

        public boolean equals(Object obj) {
            return m18276equalsimpl(this.success, obj);
        }

        public int hashCode() {
            return m18278hashCodeimpl(this.success);
        }

        public String toString() {
            return m18279toStringimpl(this.success);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ boolean m18280unboximpl() {
            return this.success;
        }

        private /* synthetic */ Result(boolean z) {
            this.success = z;
        }

        public final boolean getSuccess() {
            return this.success;
        }
    }
}
