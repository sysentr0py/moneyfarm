package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: TradingRecurringOrderDayOfMonthRequest.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "", "portfolioId", "", "dayOfMonth", "", "<init>", "(Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "getDayOfMonth$annotations", "getDayOfMonth", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrderDayOfMonthRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("dayOfMonth")
    private final int dayOfMonth;

    @SerializedName("portfolioId")
    private final String portfolioId;

    public static /* synthetic */ TradingRecurringOrderDayOfMonthRequest copy$default(TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tradingRecurringOrderDayOfMonthRequest.portfolioId;
        }
        if ((i2 & 2) != 0) {
            i = tradingRecurringOrderDayOfMonthRequest.dayOfMonth;
        }
        return tradingRecurringOrderDayOfMonthRequest.copy(str, i);
    }

    @SerialName("dayOfMonth")
    public static /* synthetic */ void getDayOfMonth$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final TradingRecurringOrderDayOfMonthRequest copy(String portfolioId, int dayOfMonth) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        return new TradingRecurringOrderDayOfMonthRequest(portfolioId, dayOfMonth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingRecurringOrderDayOfMonthRequest)) {
            return false;
        }
        TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest = (TradingRecurringOrderDayOfMonthRequest) other;
        return Intrinsics.areEqual(this.portfolioId, tradingRecurringOrderDayOfMonthRequest.portfolioId) && this.dayOfMonth == tradingRecurringOrderDayOfMonthRequest.dayOfMonth;
    }

    public int hashCode() {
        return (this.portfolioId.hashCode() * 31) + Integer.hashCode(this.dayOfMonth);
    }

    public String toString() {
        return "TradingRecurringOrderDayOfMonthRequest(portfolioId=" + this.portfolioId + ", dayOfMonth=" + this.dayOfMonth + ")";
    }

    /* compiled from: TradingRecurringOrderDayOfMonthRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingRecurringOrderDayOfMonthRequest> serializer() {
            return TradingRecurringOrderDayOfMonthRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingRecurringOrderDayOfMonthRequest(int i, String str, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TradingRecurringOrderDayOfMonthRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.dayOfMonth = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingRecurringOrderDayOfMonthRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeIntElement(serialDesc, 1, self.dayOfMonth);
    }

    public TradingRecurringOrderDayOfMonthRequest(String portfolioId, int i) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.portfolioId = portfolioId;
        this.dayOfMonth = i;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }
}
