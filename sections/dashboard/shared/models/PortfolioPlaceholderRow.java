package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPlaceholderRow.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioPlaceholderRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "info", "cta", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getTitle", "()Ljava/lang/String;", "getInfo", "getCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioPlaceholderRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final UiModelCta cta;
    private final String info;
    private final String title;

    public static /* synthetic */ PortfolioPlaceholderRow copy$default(PortfolioPlaceholderRow portfolioPlaceholderRow, String str, String str2, UiModelCta uiModelCta, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioPlaceholderRow.title;
        }
        if ((i & 2) != 0) {
            str2 = portfolioPlaceholderRow.info;
        }
        if ((i & 4) != 0) {
            uiModelCta = portfolioPlaceholderRow.cta;
        }
        return portfolioPlaceholderRow.copy(str, str2, uiModelCta);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* renamed from: component3, reason: from getter */
    public final UiModelCta getCta() {
        return this.cta;
    }

    public final PortfolioPlaceholderRow copy(String title, String info, UiModelCta cta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new PortfolioPlaceholderRow(title, info, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioPlaceholderRow)) {
            return false;
        }
        PortfolioPlaceholderRow portfolioPlaceholderRow = (PortfolioPlaceholderRow) other;
        return Intrinsics.areEqual(this.title, portfolioPlaceholderRow.title) && Intrinsics.areEqual(this.info, portfolioPlaceholderRow.info) && Intrinsics.areEqual(this.cta, portfolioPlaceholderRow.cta);
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.info.hashCode()) * 31) + this.cta.hashCode();
    }

    public String toString() {
        return "PortfolioPlaceholderRow(title=" + this.title + ", info=" + this.info + ", cta=" + this.cta + ")";
    }

    public final UiModelCta getCta() {
        return this.cta;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPlaceholderRow(String title, String info, UiModelCta cta) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.title = title;
        this.info = info;
        this.cta = cta;
    }
}
