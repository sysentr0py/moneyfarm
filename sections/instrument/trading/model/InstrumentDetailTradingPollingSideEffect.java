package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingPollingSideEffect.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;", "", "Idle", "PollingCompleted", "PollingFailed", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$Idle;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$PollingCompleted;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$PollingFailed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface InstrumentDetailTradingPollingSideEffect {

    /* compiled from: InstrumentDetailTradingPollingSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$Idle;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Idle implements InstrumentDetailTradingPollingSideEffect {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 406115586;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
        }
    }

    /* compiled from: InstrumentDetailTradingPollingSideEffect.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$PollingCompleted;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;", "order", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "constructor-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;)Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "getOrder", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class PollingCompleted implements InstrumentDetailTradingPollingSideEffect {
        private final TradingOrderEntity order;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ PollingCompleted m19705boximpl(TradingOrderEntity tradingOrderEntity) {
            return new PollingCompleted(tradingOrderEntity);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static TradingOrderEntity m19706constructorimpl(TradingOrderEntity order) {
            Intrinsics.checkNotNullParameter(order, "order");
            return order;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19707equalsimpl(TradingOrderEntity tradingOrderEntity, Object obj) {
            return (obj instanceof PollingCompleted) && Intrinsics.areEqual(tradingOrderEntity, ((PollingCompleted) obj).m19711unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19708equalsimpl0(TradingOrderEntity tradingOrderEntity, TradingOrderEntity tradingOrderEntity2) {
            return Intrinsics.areEqual(tradingOrderEntity, tradingOrderEntity2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19709hashCodeimpl(TradingOrderEntity tradingOrderEntity) {
            return tradingOrderEntity.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19710toStringimpl(TradingOrderEntity tradingOrderEntity) {
            return "PollingCompleted(order=" + tradingOrderEntity + ")";
        }

        public boolean equals(Object obj) {
            return m19707equalsimpl(this.order, obj);
        }

        public int hashCode() {
            return m19709hashCodeimpl(this.order);
        }

        public String toString() {
            return m19710toStringimpl(this.order);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ TradingOrderEntity m19711unboximpl() {
            return this.order;
        }

        private /* synthetic */ PollingCompleted(TradingOrderEntity tradingOrderEntity) {
            this.order = tradingOrderEntity;
        }

        public final TradingOrderEntity getOrder() {
            return this.order;
        }
    }

    /* compiled from: InstrumentDetailTradingPollingSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect$PollingFailed;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PollingFailed implements InstrumentDetailTradingPollingSideEffect {
        public static final int $stable = 0;
        public static final PollingFailed INSTANCE = new PollingFailed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PollingFailed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1498991502;
        }

        public String toString() {
            return "PollingFailed";
        }

        private PollingFailed() {
        }
    }
}
