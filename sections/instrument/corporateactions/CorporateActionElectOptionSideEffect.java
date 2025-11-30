package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectOptionSideEffect.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionSideEffect;", "", "GoToElectResult", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionSideEffect$GoToElectResult;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface CorporateActionElectOptionSideEffect {

    /* compiled from: CorporateActionElectOptionSideEffect.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionSideEffect$GoToElectResult;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionSideEffect;", "quantity", "Ljava/math/BigDecimal;", "constructor-impl", "(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "getQuantity", "()Ljava/math/BigDecimal;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/math/BigDecimal;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/math/BigDecimal;)I", "toString", "", "toString-impl", "(Ljava/math/BigDecimal;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class GoToElectResult implements CorporateActionElectOptionSideEffect {
        private final BigDecimal quantity;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ GoToElectResult m19132boximpl(BigDecimal bigDecimal) {
            return new GoToElectResult(bigDecimal);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static BigDecimal m19133constructorimpl(BigDecimal bigDecimal) {
            return bigDecimal;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19134equalsimpl(BigDecimal bigDecimal, Object obj) {
            return (obj instanceof GoToElectResult) && Intrinsics.areEqual(bigDecimal, ((GoToElectResult) obj).m19138unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19135equalsimpl0(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            return Intrinsics.areEqual(bigDecimal, bigDecimal2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19136hashCodeimpl(BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                return 0;
            }
            return bigDecimal.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19137toStringimpl(BigDecimal bigDecimal) {
            return "GoToElectResult(quantity=" + bigDecimal + ")";
        }

        public boolean equals(Object obj) {
            return m19134equalsimpl(this.quantity, obj);
        }

        public int hashCode() {
            return m19136hashCodeimpl(this.quantity);
        }

        public String toString() {
            return m19137toStringimpl(this.quantity);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ BigDecimal m19138unboximpl() {
            return this.quantity;
        }

        private /* synthetic */ GoToElectResult(BigDecimal bigDecimal) {
            this.quantity = bigDecimal;
        }

        public final BigDecimal getQuantity() {
            return this.quantity;
        }
    }
}
