package com.moneyfarm.sections.newproductintro.lifeinsurance.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.segment.SegmentView;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import com.moneyfarm.ui.tab.TabItemUi;
import com.moneyfarm.ui.tab.TabItemUiKt;
import com.moneyfarm.ui.tab.TabView;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetail.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail;", "", "segmentIndex", "", "header", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "sections", "", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "<init>", "(ILcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;Ljava/util/List;)V", "getSegmentIndex", "()I", "getHeader", "()Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "getSections", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "Section", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class LifeInsuranceBranchDetail {
    private final PageHeaderAdapter.Model header;
    private final List<Section> sections;
    private final int segmentIndex;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LifeInsuranceBranchDetail copy$default(LifeInsuranceBranchDetail lifeInsuranceBranchDetail, int i, PageHeaderAdapter.Model model, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lifeInsuranceBranchDetail.segmentIndex;
        }
        if ((i2 & 2) != 0) {
            model = lifeInsuranceBranchDetail.header;
        }
        if ((i2 & 4) != 0) {
            list = lifeInsuranceBranchDetail.sections;
        }
        return lifeInsuranceBranchDetail.copy(i, model, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSegmentIndex() {
        return this.segmentIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final PageHeaderAdapter.Model getHeader() {
        return this.header;
    }

    public final List<Section> component3() {
        return this.sections;
    }

    public final LifeInsuranceBranchDetail copy(int segmentIndex, PageHeaderAdapter.Model header, List<? extends Section> sections) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new LifeInsuranceBranchDetail(segmentIndex, header, sections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeInsuranceBranchDetail)) {
            return false;
        }
        LifeInsuranceBranchDetail lifeInsuranceBranchDetail = (LifeInsuranceBranchDetail) other;
        return this.segmentIndex == lifeInsuranceBranchDetail.segmentIndex && Intrinsics.areEqual(this.header, lifeInsuranceBranchDetail.header) && Intrinsics.areEqual(this.sections, lifeInsuranceBranchDetail.sections);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.segmentIndex) * 31) + this.header.hashCode()) * 31) + this.sections.hashCode();
    }

    public String toString() {
        return "LifeInsuranceBranchDetail(segmentIndex=" + this.segmentIndex + ", header=" + this.header + ", sections=" + this.sections + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceBranchDetail(int i, PageHeaderAdapter.Model header, List<? extends Section> sections) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.segmentIndex = i;
        this.header = header;
        this.sections = sections;
    }

    public final PageHeaderAdapter.Model getHeader() {
        return this.header;
    }

    public final List<Section> getSections() {
        return this.sections;
    }

    public final int getSegmentIndex() {
        return this.segmentIndex;
    }

    /* compiled from: LifeInsuranceBranchDetail.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "", "Advantages", "SectionHeader", "Features", "BranchSelector", "MultiBranchLineSelector", "Assets", "Components", "Performance", "Fees", "CostsComparison", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Advantages;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Assets;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$BranchSelector;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Components;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$CostsComparison;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Features;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$MultiBranchLineSelector;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Performance;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$SectionHeader;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Section {

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Advantages;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Advantages implements Section {
            public static final int $stable = 0;
            public static final Advantages INSTANCE = new Advantages();

            private Advantages() {
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$SectionHeader;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SectionHeader implements Section {
            public static final int $stable = 0;
            private final String title;

            public static /* synthetic */ SectionHeader copy$default(SectionHeader sectionHeader, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sectionHeader.title;
                }
                return sectionHeader.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final SectionHeader copy(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                return new SectionHeader(title);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SectionHeader) && Intrinsics.areEqual(this.title, ((SectionHeader) other).title);
            }

            public int hashCode() {
                return this.title.hashCode();
            }

            public String toString() {
                return "SectionHeader(title=" + this.title + ")";
            }

            public SectionHeader(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Features;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "items", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "infoFooterText", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getInfoFooterText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Features implements Section {
            public static final int $stable = 8;
            private final String infoFooterText;
            private final List<FeatureList.Item> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Features copy$default(Features features, List list, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = features.items;
                }
                if ((i & 2) != 0) {
                    str = features.infoFooterText;
                }
                return features.copy(list, str);
            }

            public final List<FeatureList.Item> component1() {
                return this.items;
            }

            /* renamed from: component2, reason: from getter */
            public final String getInfoFooterText() {
                return this.infoFooterText;
            }

            public final Features copy(List<FeatureList.Item> items, String infoFooterText) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new Features(items, infoFooterText);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Features)) {
                    return false;
                }
                Features features = (Features) other;
                return Intrinsics.areEqual(this.items, features.items) && Intrinsics.areEqual(this.infoFooterText, features.infoFooterText);
            }

            public int hashCode() {
                int hashCode = this.items.hashCode() * 31;
                String str = this.infoFooterText;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Features(items=" + this.items + ", infoFooterText=" + this.infoFooterText + ")";
            }

            public Features(List<FeatureList.Item> items, String str) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.items = items;
                this.infoFooterText = str;
            }

            public /* synthetic */ Features(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, (i & 2) != 0 ? null : str);
            }

            public final String getInfoFooterText() {
                return this.infoFooterText;
            }

            public final List<FeatureList.Item> getItems() {
                return this.items;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$BranchSelector;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "selectedIndex", "", "<init>", "(I)V", "getSelectedIndex", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class BranchSelector implements Section {
            public static final int $stable = 0;
            private final int selectedIndex;

            public static /* synthetic */ BranchSelector copy$default(BranchSelector branchSelector, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = branchSelector.selectedIndex;
                }
                return branchSelector.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getSelectedIndex() {
                return this.selectedIndex;
            }

            public final BranchSelector copy(int selectedIndex) {
                return new BranchSelector(selectedIndex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BranchSelector) && this.selectedIndex == ((BranchSelector) other).selectedIndex;
            }

            public int hashCode() {
                return Integer.hashCode(this.selectedIndex);
            }

            public String toString() {
                return "BranchSelector(selectedIndex=" + this.selectedIndex + ")";
            }

            public BranchSelector(int i) {
                this.selectedIndex = i;
            }

            public final int getSelectedIndex() {
                return this.selectedIndex;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$MultiBranchLineSelector;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "selectedIndex", "", "<init>", "(I)V", "getSelectedIndex", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class MultiBranchLineSelector implements Section {
            public static final int $stable = 0;
            private final int selectedIndex;

            public static /* synthetic */ MultiBranchLineSelector copy$default(MultiBranchLineSelector multiBranchLineSelector, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = multiBranchLineSelector.selectedIndex;
                }
                return multiBranchLineSelector.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getSelectedIndex() {
                return this.selectedIndex;
            }

            public final MultiBranchLineSelector copy(int selectedIndex) {
                return new MultiBranchLineSelector(selectedIndex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MultiBranchLineSelector) && this.selectedIndex == ((MultiBranchLineSelector) other).selectedIndex;
            }

            public int hashCode() {
                return Integer.hashCode(this.selectedIndex);
            }

            public String toString() {
                return "MultiBranchLineSelector(selectedIndex=" + this.selectedIndex + ")";
            }

            public MultiBranchLineSelector(int i) {
                this.selectedIndex = i;
            }

            public final int getSelectedIndex() {
                return this.selectedIndex;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Assets;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "header", "", "assetClasses", "", "Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView$ItemUI;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getAssetClasses", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Assets implements Section {
            public static final int $stable = 8;
            private final List<PortfolioAssetBreakdownView.ItemUI> assetClasses;
            private final String header;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Assets copy$default(Assets assets, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = assets.header;
                }
                if ((i & 2) != 0) {
                    list = assets.assetClasses;
                }
                return assets.copy(str, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getHeader() {
                return this.header;
            }

            public final List<PortfolioAssetBreakdownView.ItemUI> component2() {
                return this.assetClasses;
            }

            public final Assets copy(String header, List<PortfolioAssetBreakdownView.ItemUI> assetClasses) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
                return new Assets(header, assetClasses);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Assets)) {
                    return false;
                }
                Assets assets = (Assets) other;
                return Intrinsics.areEqual(this.header, assets.header) && Intrinsics.areEqual(this.assetClasses, assets.assetClasses);
            }

            public int hashCode() {
                return (this.header.hashCode() * 31) + this.assetClasses.hashCode();
            }

            public String toString() {
                return "Assets(header=" + this.header + ", assetClasses=" + this.assetClasses + ")";
            }

            public Assets(String header, List<PortfolioAssetBreakdownView.ItemUI> assetClasses) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
                this.header = header;
                this.assetClasses = assetClasses;
            }

            public final List<PortfolioAssetBreakdownView.ItemUI> getAssetClasses() {
                return this.assetClasses;
            }

            public final String getHeader() {
                return this.header;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Components;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "header", "", "components", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getComponents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Components implements Section {
            public static final int $stable = 8;
            private final List<PortfolioComponentsBreakdownView.ItemUI> components;
            private final String header;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Components copy$default(Components components, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = components.header;
                }
                if ((i & 2) != 0) {
                    list = components.components;
                }
                return components.copy(str, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getHeader() {
                return this.header;
            }

            public final List<PortfolioComponentsBreakdownView.ItemUI> component2() {
                return this.components;
            }

            public final Components copy(String header, List<PortfolioComponentsBreakdownView.ItemUI> components) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(components, "components");
                return new Components(header, components);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Components)) {
                    return false;
                }
                Components components = (Components) other;
                return Intrinsics.areEqual(this.header, components.header) && Intrinsics.areEqual(this.components, components.components);
            }

            public int hashCode() {
                return (this.header.hashCode() * 31) + this.components.hashCode();
            }

            public String toString() {
                return "Components(header=" + this.header + ", components=" + this.components + ")";
            }

            public Components(String header, List<PortfolioComponentsBreakdownView.ItemUI> components) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(components, "components");
                this.header = header;
                this.components = components;
            }

            public final List<PortfolioComponentsBreakdownView.ItemUI> getComponents() {
                return this.components;
            }

            public final String getHeader() {
                return this.header;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Performance;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "bestYear", "", "worstYear", "fakeGraphRes", "", "<init>", "(FFI)V", "getBestYear", "()F", "getWorstYear", "getFakeGraphRes", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Performance implements Section {
            public static final int $stable = 0;
            private final float bestYear;
            private final int fakeGraphRes;
            private final float worstYear;

            public static /* synthetic */ Performance copy$default(Performance performance, float f, float f2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    f = performance.bestYear;
                }
                if ((i2 & 2) != 0) {
                    f2 = performance.worstYear;
                }
                if ((i2 & 4) != 0) {
                    i = performance.fakeGraphRes;
                }
                return performance.copy(f, f2, i);
            }

            /* renamed from: component1, reason: from getter */
            public final float getBestYear() {
                return this.bestYear;
            }

            /* renamed from: component2, reason: from getter */
            public final float getWorstYear() {
                return this.worstYear;
            }

            /* renamed from: component3, reason: from getter */
            public final int getFakeGraphRes() {
                return this.fakeGraphRes;
            }

            public final Performance copy(float bestYear, float worstYear, int fakeGraphRes) {
                return new Performance(bestYear, worstYear, fakeGraphRes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Performance)) {
                    return false;
                }
                Performance performance = (Performance) other;
                return Float.compare(this.bestYear, performance.bestYear) == 0 && Float.compare(this.worstYear, performance.worstYear) == 0 && this.fakeGraphRes == performance.fakeGraphRes;
            }

            public int hashCode() {
                return (((Float.hashCode(this.bestYear) * 31) + Float.hashCode(this.worstYear)) * 31) + Integer.hashCode(this.fakeGraphRes);
            }

            public String toString() {
                return "Performance(bestYear=" + this.bestYear + ", worstYear=" + this.worstYear + ", fakeGraphRes=" + this.fakeGraphRes + ")";
            }

            public Performance(float f, float f2, int i) {
                this.bestYear = f;
                this.worstYear = f2;
                this.fakeGraphRes = i;
            }

            public final float getBestYear() {
                return this.bestYear;
            }

            public final int getFakeGraphRes() {
                return this.fakeGraphRes;
            }

            public final float getWorstYear() {
                return this.worstYear;
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0011\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\"\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "separateManagement", "", "getSeparateManagement", "()F", "unitLinked", "getUnitLinked", "()Ljava/lang/Float;", "guaranteedMoney", "getGuaranteedMoney", "staticFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "getStaticFees", "()Larrow/core/Either;", "MultiBranch", "FirstBranch", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$FirstBranch;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$MultiBranch;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface Fees extends Section {
            float getGuaranteedMoney();

            float getSeparateManagement();

            Either<MfErrorEntity, StaticFeesEntity> getStaticFees();

            Float getUnitLinked();

            /* compiled from: LifeInsuranceBranchDetail.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$MultiBranch;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees;", "separateManagement", "", "unitLinked", "guaranteedMoney", "staticFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "<init>", "(FFFLarrow/core/Either;)V", "getSeparateManagement", "()F", "getUnitLinked", "()Ljava/lang/Float;", "getGuaranteedMoney", "getStaticFees", "()Larrow/core/Either;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class MultiBranch implements Fees {
                public static final int $stable = 8;
                private final float guaranteedMoney;
                private final float separateManagement;
                private final Either<MfErrorEntity, StaticFeesEntity> staticFees;
                private final float unitLinked;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MultiBranch copy$default(MultiBranch multiBranch, float f, float f2, float f3, Either either, int i, Object obj) {
                    if ((i & 1) != 0) {
                        f = multiBranch.separateManagement;
                    }
                    if ((i & 2) != 0) {
                        f2 = multiBranch.unitLinked;
                    }
                    if ((i & 4) != 0) {
                        f3 = multiBranch.guaranteedMoney;
                    }
                    if ((i & 8) != 0) {
                        either = multiBranch.staticFees;
                    }
                    return multiBranch.copy(f, f2, f3, either);
                }

                /* renamed from: component1, reason: from getter */
                public final float getSeparateManagement() {
                    return this.separateManagement;
                }

                /* renamed from: component2, reason: from getter */
                public final float getUnitLinked() {
                    return this.unitLinked;
                }

                /* renamed from: component3, reason: from getter */
                public final float getGuaranteedMoney() {
                    return this.guaranteedMoney;
                }

                public final Either<MfErrorEntity, StaticFeesEntity> component4() {
                    return this.staticFees;
                }

                public final MultiBranch copy(float separateManagement, float unitLinked, float guaranteedMoney, Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
                    return new MultiBranch(separateManagement, unitLinked, guaranteedMoney, staticFees);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof MultiBranch)) {
                        return false;
                    }
                    MultiBranch multiBranch = (MultiBranch) other;
                    return Float.compare(this.separateManagement, multiBranch.separateManagement) == 0 && Float.compare(this.unitLinked, multiBranch.unitLinked) == 0 && Float.compare(this.guaranteedMoney, multiBranch.guaranteedMoney) == 0 && Intrinsics.areEqual(this.staticFees, multiBranch.staticFees);
                }

                public int hashCode() {
                    int hashCode = ((((Float.hashCode(this.separateManagement) * 31) + Float.hashCode(this.unitLinked)) * 31) + Float.hashCode(this.guaranteedMoney)) * 31;
                    Either<MfErrorEntity, StaticFeesEntity> either = this.staticFees;
                    return hashCode + (either == null ? 0 : either.hashCode());
                }

                public String toString() {
                    return "MultiBranch(separateManagement=" + this.separateManagement + ", unitLinked=" + this.unitLinked + ", guaranteedMoney=" + this.guaranteedMoney + ", staticFees=" + this.staticFees + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public MultiBranch(float f, float f2, float f3, Either<? extends MfErrorEntity, StaticFeesEntity> either) {
                    this.separateManagement = f;
                    this.unitLinked = f2;
                    this.guaranteedMoney = f3;
                    this.staticFees = either;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public float getSeparateManagement() {
                    return this.separateManagement;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public Float getUnitLinked() {
                    return Float.valueOf(this.unitLinked);
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public float getGuaranteedMoney() {
                    return this.guaranteedMoney;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public Either<MfErrorEntity, StaticFeesEntity> getStaticFees() {
                    return this.staticFees;
                }
            }

            /* compiled from: LifeInsuranceBranchDetail.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0003JH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$FirstBranch;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees;", "separateManagement", "", "unitLinked", "guaranteedMoney", "staticFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "<init>", "(FLjava/lang/Float;FLarrow/core/Either;)V", "getSeparateManagement", "()F", "getUnitLinked", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getGuaranteedMoney", "getStaticFees", "()Larrow/core/Either;", "component1", "component2", "component3", "component4", "copy", "(FLjava/lang/Float;FLarrow/core/Either;)Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$FirstBranch;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class FirstBranch implements Fees {
                public static final int $stable = 8;
                private final float guaranteedMoney;
                private final float separateManagement;
                private final Either<MfErrorEntity, StaticFeesEntity> staticFees;
                private final Float unitLinked;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ FirstBranch copy$default(FirstBranch firstBranch, float f, Float f2, float f3, Either either, int i, Object obj) {
                    if ((i & 1) != 0) {
                        f = firstBranch.separateManagement;
                    }
                    if ((i & 2) != 0) {
                        f2 = firstBranch.unitLinked;
                    }
                    if ((i & 4) != 0) {
                        f3 = firstBranch.guaranteedMoney;
                    }
                    if ((i & 8) != 0) {
                        either = firstBranch.staticFees;
                    }
                    return firstBranch.copy(f, f2, f3, either);
                }

                /* renamed from: component1, reason: from getter */
                public final float getSeparateManagement() {
                    return this.separateManagement;
                }

                /* renamed from: component2, reason: from getter */
                public final Float getUnitLinked() {
                    return this.unitLinked;
                }

                /* renamed from: component3, reason: from getter */
                public final float getGuaranteedMoney() {
                    return this.guaranteedMoney;
                }

                public final Either<MfErrorEntity, StaticFeesEntity> component4() {
                    return this.staticFees;
                }

                public final FirstBranch copy(float separateManagement, Float unitLinked, float guaranteedMoney, Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
                    return new FirstBranch(separateManagement, unitLinked, guaranteedMoney, staticFees);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof FirstBranch)) {
                        return false;
                    }
                    FirstBranch firstBranch = (FirstBranch) other;
                    return Float.compare(this.separateManagement, firstBranch.separateManagement) == 0 && Intrinsics.areEqual((Object) this.unitLinked, (Object) firstBranch.unitLinked) && Float.compare(this.guaranteedMoney, firstBranch.guaranteedMoney) == 0 && Intrinsics.areEqual(this.staticFees, firstBranch.staticFees);
                }

                public int hashCode() {
                    int hashCode = Float.hashCode(this.separateManagement) * 31;
                    Float f = this.unitLinked;
                    int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + Float.hashCode(this.guaranteedMoney)) * 31;
                    Either<MfErrorEntity, StaticFeesEntity> either = this.staticFees;
                    return hashCode2 + (either != null ? either.hashCode() : 0);
                }

                public String toString() {
                    return "FirstBranch(separateManagement=" + this.separateManagement + ", unitLinked=" + this.unitLinked + ", guaranteedMoney=" + this.guaranteedMoney + ", staticFees=" + this.staticFees + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public FirstBranch(float f, Float f2, float f3, Either<? extends MfErrorEntity, StaticFeesEntity> either) {
                    this.separateManagement = f;
                    this.unitLinked = f2;
                    this.guaranteedMoney = f3;
                    this.staticFees = either;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public float getSeparateManagement() {
                    return this.separateManagement;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public Float getUnitLinked() {
                    return this.unitLinked;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public float getGuaranteedMoney() {
                    return this.guaranteedMoney;
                }

                @Override // com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees
                public Either<MfErrorEntity, StaticFeesEntity> getStaticFees() {
                    return this.staticFees;
                }
            }
        }

        /* compiled from: LifeInsuranceBranchDetail.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$CostsComparison;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "title", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class CostsComparison implements Section {
            public static final int $stable = 0;
            private final String description;
            private final String title;

            public static /* synthetic */ CostsComparison copy$default(CostsComparison costsComparison, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = costsComparison.title;
                }
                if ((i & 2) != 0) {
                    str2 = costsComparison.description;
                }
                return costsComparison.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final CostsComparison copy(String title, String description) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                return new CostsComparison(title, description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CostsComparison)) {
                    return false;
                }
                CostsComparison costsComparison = (CostsComparison) other;
                return Intrinsics.areEqual(this.title, costsComparison.title) && Intrinsics.areEqual(this.description, costsComparison.description);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.description.hashCode();
            }

            public String toString() {
                return "CostsComparison(title=" + this.title + ", description=" + this.description + ")";
            }

            public CostsComparison(String title, String description) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                this.title = title;
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }

    /* compiled from: LifeInsuranceBranchDetail.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0016¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Companion;", "", "<init>", "()V", "firstBranchLineFeesSection", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$FirstBranch;", "staticFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "multiBranchLineFeesSection", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees$MultiBranch;", "line", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "toLifeInsuranceBranch", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "", "setupSegmentView", "", "segmentView", "Lcom/moneyfarm/ui/segment/SegmentView;", "onBranchChange", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/tab/TabView;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Section.Fees.FirstBranch firstBranchLineFeesSection(Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
            return new Section.Fees.FirstBranch(0.0135f, null, 1.0f, staticFees);
        }

        public final Section.Fees.MultiBranch multiBranchLineFeesSection(LifeInsuranceLine.MultiBranch line, Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
            Intrinsics.checkNotNullParameter(line, "line");
            if (!Intrinsics.areEqual(line, LifeInsuranceLine.MultiBranch.LineA.INSTANCE) && !Intrinsics.areEqual(line, LifeInsuranceLine.MultiBranch.LineB.INSTANCE)) {
                if (Intrinsics.areEqual(line, LifeInsuranceLine.MultiBranch.LineC.INSTANCE)) {
                    return new Section.Fees.MultiBranch(0.006f, 0.0069f, 0.4f, staticFees);
                }
                if (Intrinsics.areEqual(line, LifeInsuranceLine.MultiBranch.LineD.INSTANCE)) {
                    return new Section.Fees.MultiBranch(0.0045f, 0.00805f, 0.3f, staticFees);
                }
                if (Intrinsics.areEqual(line, LifeInsuranceLine.MultiBranch.LineE.INSTANCE)) {
                    return new Section.Fees.MultiBranch(0.003f, 0.0092f, 0.2f, staticFees);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new Section.Fees.MultiBranch(0.0075f, 0.00575f, 0.5f, staticFees);
        }

        private final LifeInsuranceBranch toLifeInsuranceBranch(int i) {
            if (i == 0) {
                return LifeInsuranceBranch.MULTI_BRANCH;
            }
            if (i == 1) {
                return LifeInsuranceBranch.FIRST_BRANCH;
            }
            throw new IllegalArgumentException("No life insurance branch with index " + i + " found");
        }

        public final void setupSegmentView(SegmentView segmentView, final Function1<? super LifeInsuranceBranch, Unit> onBranchChange) {
            Intrinsics.checkNotNullParameter(segmentView, "segmentView");
            Intrinsics.checkNotNullParameter(onBranchChange, "onBranchChange");
            segmentView.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16318x865d5899(), new MfSParam[0]), null, 0, 0, 0, 24, null), new UISegmentItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16313x80683f90(), new MfSParam[0]), null, 1, 0, 0, 24, null)}));
            segmentView.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = LifeInsuranceBranchDetail.Companion.setupSegmentView$lambda$1$lambda$0(Function1.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                    return unit;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupSegmentView$lambda$1$lambda$0(Function1 function1, int i, UISegmentItem uISegmentItem) {
            Intrinsics.checkNotNullParameter(uISegmentItem, "<unused var>");
            function1.invoke(LifeInsuranceBranchDetail.INSTANCE.toLifeInsuranceBranch(i));
            return Unit.INSTANCE;
        }

        public final void setupSegmentView(TabView segmentView, final Function1<? super LifeInsuranceBranch, Unit> onBranchChange) {
            Intrinsics.checkNotNullParameter(segmentView, "segmentView");
            Intrinsics.checkNotNullParameter(onBranchChange, "onBranchChange");
            segmentView.setSegmentItems(CollectionsKt.listOf((Object[]) new TabItemUi[]{TabItemUiKt.TabItemUi(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16318x865d5899(), new MfSParam[0])), TabItemUiKt.TabItemUi(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16313x80683f90(), new MfSParam[0]))}));
            segmentView.setSelectedTabItem(segmentView.getSegmentItems().get(0));
            segmentView.setActionOnClick(new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = LifeInsuranceBranchDetail.Companion.setupSegmentView$lambda$3$lambda$2(Function1.this, ((Integer) obj).intValue());
                    return unit;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setupSegmentView$lambda$3$lambda$2(Function1 function1, int i) {
            function1.invoke(LifeInsuranceBranchDetail.INSTANCE.toLifeInsuranceBranch(i));
            return Unit.INSTANCE;
        }
    }
}
