package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSelectPortfolio.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState;", "", "headingTitle", "", "headingMarkdown", "title", "ctaLabel", "portfolios", "", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState$Portfolio;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingMarkdown", "getTitle", "getCtaLabel", "getPortfolios", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Portfolio", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaSelectPortfolioUiState {
    public static final int $stable = 8;
    private final String ctaLabel;
    private final String headingMarkdown;
    private final String headingTitle;
    private final List<Portfolio> portfolios;
    private final String title;

    public static /* synthetic */ TransferIsaSelectPortfolioUiState copy$default(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaSelectPortfolioUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaSelectPortfolioUiState.headingMarkdown;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaSelectPortfolioUiState.title;
        }
        if ((i & 8) != 0) {
            str4 = transferIsaSelectPortfolioUiState.ctaLabel;
        }
        if ((i & 16) != 0) {
            list = transferIsaSelectPortfolioUiState.portfolios;
        }
        List list2 = list;
        String str5 = str3;
        return transferIsaSelectPortfolioUiState.copy(str, str2, str5, str4, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final List<Portfolio> component5() {
        return this.portfolios;
    }

    public final TransferIsaSelectPortfolioUiState copy(String headingTitle, String headingMarkdown, String title, String ctaLabel, List<Portfolio> portfolios) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        return new TransferIsaSelectPortfolioUiState(headingTitle, headingMarkdown, title, ctaLabel, portfolios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSelectPortfolioUiState)) {
            return false;
        }
        TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState = (TransferIsaSelectPortfolioUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaSelectPortfolioUiState.headingTitle) && Intrinsics.areEqual(this.headingMarkdown, transferIsaSelectPortfolioUiState.headingMarkdown) && Intrinsics.areEqual(this.title, transferIsaSelectPortfolioUiState.title) && Intrinsics.areEqual(this.ctaLabel, transferIsaSelectPortfolioUiState.ctaLabel) && Intrinsics.areEqual(this.portfolios, transferIsaSelectPortfolioUiState.portfolios);
    }

    public int hashCode() {
        return (((((((this.headingTitle.hashCode() * 31) + this.headingMarkdown.hashCode()) * 31) + this.title.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + this.portfolios.hashCode();
    }

    public String toString() {
        return "TransferIsaSelectPortfolioUiState(headingTitle=" + this.headingTitle + ", headingMarkdown=" + this.headingMarkdown + ", title=" + this.title + ", ctaLabel=" + this.ctaLabel + ", portfolios=" + this.portfolios + ")";
    }

    /* compiled from: TransferIsaSelectPortfolio.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState$Portfolio;", "", "id", "", "name", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getSelected", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Portfolio {
        public static final int $stable = 0;
        private final String id;
        private final String name;
        private final boolean selected;

        public static /* synthetic */ Portfolio copy$default(Portfolio portfolio, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = portfolio.id;
            }
            if ((i & 2) != 0) {
                str2 = portfolio.name;
            }
            if ((i & 4) != 0) {
                z = portfolio.selected;
            }
            return portfolio.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        public final Portfolio copy(String id, String name, boolean selected) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Portfolio(id, name, selected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Portfolio)) {
                return false;
            }
            Portfolio portfolio = (Portfolio) other;
            return Intrinsics.areEqual(this.id, portfolio.id) && Intrinsics.areEqual(this.name, portfolio.name) && this.selected == portfolio.selected;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "Portfolio(id=" + this.id + ", name=" + this.name + ", selected=" + this.selected + ")";
        }

        public Portfolio(String id, String name, boolean z) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
            this.selected = z;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getSelected() {
            return this.selected;
        }
    }

    public TransferIsaSelectPortfolioUiState(String headingTitle, String headingMarkdown, String title, String ctaLabel, List<Portfolio> portfolios) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        this.headingTitle = headingTitle;
        this.headingMarkdown = headingMarkdown;
        this.title = title;
        this.ctaLabel = ctaLabel;
        this.portfolios = portfolios;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final List<Portfolio> getPortfolios() {
        return this.portfolios;
    }

    public final String getTitle() {
        return this.title;
    }
}
