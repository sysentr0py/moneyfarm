package com.moneyfarm.sections.recommendationReview.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendationReviewSummary.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00010BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jo\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary;", "Ljava/io/Serializable;", "portfolioId", "", "title", "unchangedTitle", "investmentAllocation", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "investmentStyle", "level", "timeHorizon", "themes", "ctaStyle", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;Lcom/moneyfarm/ui/ButtonSimple$Style;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getTitle", "getUnchangedTitle", "getInvestmentAllocation", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "getInvestmentStyle", "getLevel", "getTimeHorizon", "getThemes", "getCtaStyle", "()Lcom/moneyfarm/ui/ButtonSimple$Style;", "getCtaLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class RecommendationReviewSummary implements Serializable {
    public static final int $stable = 0;
    private final String ctaLabel;
    private final ButtonSimple.Style ctaStyle;
    private final Entry investmentAllocation;
    private final Entry investmentStyle;
    private final Entry level;
    private final String portfolioId;
    private final Entry themes;
    private final Entry timeHorizon;
    private final String title;
    private final String unchangedTitle;

    public static /* synthetic */ RecommendationReviewSummary copy$default(RecommendationReviewSummary recommendationReviewSummary, String str, String str2, String str3, Entry entry, Entry entry2, Entry entry3, Entry entry4, Entry entry5, ButtonSimple.Style style, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendationReviewSummary.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = recommendationReviewSummary.title;
        }
        if ((i & 4) != 0) {
            str3 = recommendationReviewSummary.unchangedTitle;
        }
        if ((i & 8) != 0) {
            entry = recommendationReviewSummary.investmentAllocation;
        }
        if ((i & 16) != 0) {
            entry2 = recommendationReviewSummary.investmentStyle;
        }
        if ((i & 32) != 0) {
            entry3 = recommendationReviewSummary.level;
        }
        if ((i & 64) != 0) {
            entry4 = recommendationReviewSummary.timeHorizon;
        }
        if ((i & 128) != 0) {
            entry5 = recommendationReviewSummary.themes;
        }
        if ((i & 256) != 0) {
            style = recommendationReviewSummary.ctaStyle;
        }
        if ((i & 512) != 0) {
            str4 = recommendationReviewSummary.ctaLabel;
        }
        ButtonSimple.Style style2 = style;
        String str5 = str4;
        Entry entry6 = entry4;
        Entry entry7 = entry5;
        Entry entry8 = entry2;
        Entry entry9 = entry3;
        return recommendationReviewSummary.copy(str, str2, str3, entry, entry8, entry9, entry6, entry7, style2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUnchangedTitle() {
        return this.unchangedTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final Entry getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    /* renamed from: component5, reason: from getter */
    public final Entry getInvestmentStyle() {
        return this.investmentStyle;
    }

    /* renamed from: component6, reason: from getter */
    public final Entry getLevel() {
        return this.level;
    }

    /* renamed from: component7, reason: from getter */
    public final Entry getTimeHorizon() {
        return this.timeHorizon;
    }

    /* renamed from: component8, reason: from getter */
    public final Entry getThemes() {
        return this.themes;
    }

    /* renamed from: component9, reason: from getter */
    public final ButtonSimple.Style getCtaStyle() {
        return this.ctaStyle;
    }

    public final RecommendationReviewSummary copy(String portfolioId, String title, String unchangedTitle, Entry investmentAllocation, Entry investmentStyle, Entry level, Entry timeHorizon, Entry themes, ButtonSimple.Style ctaStyle, String ctaLabel) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(unchangedTitle, "unchangedTitle");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
        Intrinsics.checkNotNullParameter(themes, "themes");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new RecommendationReviewSummary(portfolioId, title, unchangedTitle, investmentAllocation, investmentStyle, level, timeHorizon, themes, ctaStyle, ctaLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationReviewSummary)) {
            return false;
        }
        RecommendationReviewSummary recommendationReviewSummary = (RecommendationReviewSummary) other;
        return Intrinsics.areEqual(this.portfolioId, recommendationReviewSummary.portfolioId) && Intrinsics.areEqual(this.title, recommendationReviewSummary.title) && Intrinsics.areEqual(this.unchangedTitle, recommendationReviewSummary.unchangedTitle) && Intrinsics.areEqual(this.investmentAllocation, recommendationReviewSummary.investmentAllocation) && Intrinsics.areEqual(this.investmentStyle, recommendationReviewSummary.investmentStyle) && Intrinsics.areEqual(this.level, recommendationReviewSummary.level) && Intrinsics.areEqual(this.timeHorizon, recommendationReviewSummary.timeHorizon) && Intrinsics.areEqual(this.themes, recommendationReviewSummary.themes) && Intrinsics.areEqual(this.ctaStyle, recommendationReviewSummary.ctaStyle) && Intrinsics.areEqual(this.ctaLabel, recommendationReviewSummary.ctaLabel);
    }

    public int hashCode() {
        int hashCode = ((((this.portfolioId.hashCode() * 31) + this.title.hashCode()) * 31) + this.unchangedTitle.hashCode()) * 31;
        Entry entry = this.investmentAllocation;
        return ((((((((((((hashCode + (entry == null ? 0 : entry.hashCode())) * 31) + this.investmentStyle.hashCode()) * 31) + this.level.hashCode()) * 31) + this.timeHorizon.hashCode()) * 31) + this.themes.hashCode()) * 31) + this.ctaStyle.hashCode()) * 31) + this.ctaLabel.hashCode();
    }

    public String toString() {
        return "RecommendationReviewSummary(portfolioId=" + this.portfolioId + ", title=" + this.title + ", unchangedTitle=" + this.unchangedTitle + ", investmentAllocation=" + this.investmentAllocation + ", investmentStyle=" + this.investmentStyle + ", level=" + this.level + ", timeHorizon=" + this.timeHorizon + ", themes=" + this.themes + ", ctaStyle=" + this.ctaStyle + ", ctaLabel=" + this.ctaLabel + ")";
    }

    public RecommendationReviewSummary(String portfolioId, String title, String unchangedTitle, Entry entry, Entry investmentStyle, Entry level, Entry timeHorizon, Entry themes, ButtonSimple.Style ctaStyle, String ctaLabel) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(unchangedTitle, "unchangedTitle");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
        Intrinsics.checkNotNullParameter(themes, "themes");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.portfolioId = portfolioId;
        this.title = title;
        this.unchangedTitle = unchangedTitle;
        this.investmentAllocation = entry;
        this.investmentStyle = investmentStyle;
        this.level = level;
        this.timeHorizon = timeHorizon;
        this.themes = themes;
        this.ctaStyle = ctaStyle;
        this.ctaLabel = ctaLabel;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnchangedTitle() {
        return this.unchangedTitle;
    }

    public final Entry getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final Entry getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final Entry getLevel() {
        return this.level;
    }

    public final Entry getTimeHorizon() {
        return this.timeHorizon;
    }

    public final Entry getThemes() {
        return this.themes;
    }

    public final ButtonSimple.Style getCtaStyle() {
        return this.ctaStyle;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* compiled from: RecommendationReviewSummary.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\b\tJ\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "Ljava/io/Serializable;", "label", "", "getLabel", "()Ljava/lang/String;", "isChanged", "", "SimpleEntry", "ListEntry", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry$ListEntry;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry$SimpleEntry;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Entry extends Serializable {
        String getLabel();

        boolean isChanged();

        /* compiled from: RecommendationReviewSummary.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry$SimpleEntry;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "label", "", "prevValue", "newValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getPrevValue", "getNewValue", "isChanged", "", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SimpleEntry implements Entry {
            public static final int $stable = 0;
            private final String label;
            private final String newValue;
            private final String prevValue;

            public static /* synthetic */ SimpleEntry copy$default(SimpleEntry simpleEntry, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = simpleEntry.label;
                }
                if ((i & 2) != 0) {
                    str2 = simpleEntry.prevValue;
                }
                if ((i & 4) != 0) {
                    str3 = simpleEntry.newValue;
                }
                return simpleEntry.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPrevValue() {
                return this.prevValue;
            }

            /* renamed from: component3, reason: from getter */
            public final String getNewValue() {
                return this.newValue;
            }

            public final SimpleEntry copy(String label, String prevValue, String newValue) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(prevValue, "prevValue");
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                return new SimpleEntry(label, prevValue, newValue);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SimpleEntry)) {
                    return false;
                }
                SimpleEntry simpleEntry = (SimpleEntry) other;
                return Intrinsics.areEqual(this.label, simpleEntry.label) && Intrinsics.areEqual(this.prevValue, simpleEntry.prevValue) && Intrinsics.areEqual(this.newValue, simpleEntry.newValue);
            }

            public int hashCode() {
                return (((this.label.hashCode() * 31) + this.prevValue.hashCode()) * 31) + this.newValue.hashCode();
            }

            public String toString() {
                return "SimpleEntry(label=" + this.label + ", prevValue=" + this.prevValue + ", newValue=" + this.newValue + ")";
            }

            public SimpleEntry(String label, String prevValue, String newValue) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(prevValue, "prevValue");
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.label = label;
                this.prevValue = prevValue;
                this.newValue = newValue;
            }

            @Override // com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary.Entry
            public String getLabel() {
                return this.label;
            }

            public final String getNewValue() {
                return this.newValue;
            }

            public final String getPrevValue() {
                return this.prevValue;
            }

            @Override // com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary.Entry
            public boolean isChanged() {
                return !Intrinsics.areEqual(this.prevValue, this.newValue);
            }
        }

        /* compiled from: RecommendationReviewSummary.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry$ListEntry;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "label", "", "prevValues", "", "newValues", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getPrevValues", "()Ljava/util/List;", "getNewValues", "isChanged", "", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ListEntry implements Entry {
            public static final int $stable = 8;
            private final String label;
            private final List<String> newValues;
            private final List<String> prevValues;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ListEntry copy$default(ListEntry listEntry, String str, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = listEntry.label;
                }
                if ((i & 2) != 0) {
                    list = listEntry.prevValues;
                }
                if ((i & 4) != 0) {
                    list2 = listEntry.newValues;
                }
                return listEntry.copy(str, list, list2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final List<String> component2() {
                return this.prevValues;
            }

            public final List<String> component3() {
                return this.newValues;
            }

            public final ListEntry copy(String label, List<String> prevValues, List<String> newValues) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(prevValues, "prevValues");
                Intrinsics.checkNotNullParameter(newValues, "newValues");
                return new ListEntry(label, prevValues, newValues);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ListEntry)) {
                    return false;
                }
                ListEntry listEntry = (ListEntry) other;
                return Intrinsics.areEqual(this.label, listEntry.label) && Intrinsics.areEqual(this.prevValues, listEntry.prevValues) && Intrinsics.areEqual(this.newValues, listEntry.newValues);
            }

            public int hashCode() {
                return (((this.label.hashCode() * 31) + this.prevValues.hashCode()) * 31) + this.newValues.hashCode();
            }

            public String toString() {
                return "ListEntry(label=" + this.label + ", prevValues=" + this.prevValues + ", newValues=" + this.newValues + ")";
            }

            public ListEntry(String label, List<String> prevValues, List<String> newValues) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(prevValues, "prevValues");
                Intrinsics.checkNotNullParameter(newValues, "newValues");
                this.label = label;
                this.prevValues = prevValues;
                this.newValues = newValues;
            }

            @Override // com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary.Entry
            public String getLabel() {
                return this.label;
            }

            public final List<String> getNewValues() {
                return this.newValues;
            }

            public final List<String> getPrevValues() {
                return this.prevValues;
            }

            @Override // com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary.Entry
            public boolean isChanged() {
                return !Intrinsics.areEqual(CollectionsKt.sorted(this.prevValues), CollectionsKt.sorted(this.newValues));
            }
        }
    }
}
