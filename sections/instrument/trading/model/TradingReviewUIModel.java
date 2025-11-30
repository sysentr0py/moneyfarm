package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingReviewUIModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingReviewUIModel;", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "footer", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getEntries", "()Ljava/util/List;", "getFooter", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class TradingReviewUIModel {
    public static final int $stable = 8;
    private final List<OrderItemUIModel> entries;
    private final String footer;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TradingReviewUIModel copy$default(TradingReviewUIModel tradingReviewUIModel, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tradingReviewUIModel.entries;
        }
        if ((i & 2) != 0) {
            str = tradingReviewUIModel.footer;
        }
        return tradingReviewUIModel.copy(list, str);
    }

    public final List<OrderItemUIModel> component1() {
        return this.entries;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    public final TradingReviewUIModel copy(List<? extends OrderItemUIModel> entries, String footer) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new TradingReviewUIModel(entries, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingReviewUIModel)) {
            return false;
        }
        TradingReviewUIModel tradingReviewUIModel = (TradingReviewUIModel) other;
        return Intrinsics.areEqual(this.entries, tradingReviewUIModel.entries) && Intrinsics.areEqual(this.footer, tradingReviewUIModel.footer);
    }

    public int hashCode() {
        int hashCode = this.entries.hashCode() * 31;
        String str = this.footer;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TradingReviewUIModel(entries=" + this.entries + ", footer=" + this.footer + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradingReviewUIModel(List<? extends OrderItemUIModel> entries, String str) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
        this.footer = str;
    }

    public final List<OrderItemUIModel> getEntries() {
        return this.entries;
    }

    public final String getFooter() {
        return this.footer;
    }
}
