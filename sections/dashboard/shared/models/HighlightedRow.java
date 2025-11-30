package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HighlightedRow.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/HighlightedRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "header", "", "cards", "", "Lcom/moneyfarm/domain/products/ProductUtils$MediumCardUiData;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class HighlightedRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final List<ProductUtils.MediumCardUiData> cards;
    private final String header;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HighlightedRow copy$default(HighlightedRow highlightedRow, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = highlightedRow.header;
        }
        if ((i & 2) != 0) {
            list = highlightedRow.cards;
        }
        return highlightedRow.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public final List<ProductUtils.MediumCardUiData> component2() {
        return this.cards;
    }

    public final HighlightedRow copy(String header, List<ProductUtils.MediumCardUiData> cards) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new HighlightedRow(header, cards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HighlightedRow)) {
            return false;
        }
        HighlightedRow highlightedRow = (HighlightedRow) other;
        return Intrinsics.areEqual(this.header, highlightedRow.header) && Intrinsics.areEqual(this.cards, highlightedRow.cards);
    }

    public int hashCode() {
        return (this.header.hashCode() * 31) + this.cards.hashCode();
    }

    public String toString() {
        return "HighlightedRow(header=" + this.header + ", cards=" + this.cards + ")";
    }

    public final List<ProductUtils.MediumCardUiData> getCards() {
        return this.cards;
    }

    public final String getHeader() {
        return this.header;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightedRow(String header, List<ProductUtils.MediumCardUiData> cards) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.header = header;
        this.cards = cards;
    }
}
