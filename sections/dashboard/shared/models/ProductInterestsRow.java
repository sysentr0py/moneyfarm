package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductInterestsRow.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ProductInterestsRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "interests", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ProductInterestsRow$ProductInterest;", "<init>", "(Ljava/util/List;)V", "getInterests", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "ProductInterest", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductInterestsRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final List<ProductInterest> interests;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInterestsRow copy$default(ProductInterestsRow productInterestsRow, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = productInterestsRow.interests;
        }
        return productInterestsRow.copy(list);
    }

    public final List<ProductInterest> component1() {
        return this.interests;
    }

    public final ProductInterestsRow copy(List<ProductInterest> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        return new ProductInterestsRow(interests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductInterestsRow) && Intrinsics.areEqual(this.interests, ((ProductInterestsRow) other).interests);
    }

    public int hashCode() {
        return this.interests.hashCode();
    }

    public String toString() {
        return "ProductInterestsRow(interests=" + this.interests + ")";
    }

    public final List<ProductInterest> getInterests() {
        return this.interests;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductInterestsRow(List<ProductInterest> interests) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(interests, "interests");
        this.interests = interests;
    }

    /* compiled from: ProductInterestsRow.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ProductInterestsRow$ProductInterest;", "", "illustration", "", "badgeLabel", "", "badgeStyle", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "value", "onCardClick", "Lkotlin/Function0;", "", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/ds/composables/MfTag$Style;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getIllustration", "()I", "getBadgeLabel", "()Ljava/lang/String;", "getBadgeStyle", "()Lcom/moneyfarm/ds/composables/MfTag$Style;", "getValue", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductInterest {
        public static final int $stable = 0;
        private final String badgeLabel;
        private final MfTag.Style badgeStyle;
        private final int illustration;
        private final Function0<Unit> onCardClick;
        private final String value;

        public static /* synthetic */ ProductInterest copy$default(ProductInterest productInterest, int i, String str, MfTag.Style style, String str2, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = productInterest.illustration;
            }
            if ((i2 & 2) != 0) {
                str = productInterest.badgeLabel;
            }
            if ((i2 & 4) != 0) {
                style = productInterest.badgeStyle;
            }
            if ((i2 & 8) != 0) {
                str2 = productInterest.value;
            }
            if ((i2 & 16) != 0) {
                function0 = productInterest.onCardClick;
            }
            Function0 function02 = function0;
            MfTag.Style style2 = style;
            return productInterest.copy(i, str, style2, str2, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIllustration() {
            return this.illustration;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBadgeLabel() {
            return this.badgeLabel;
        }

        /* renamed from: component3, reason: from getter */
        public final MfTag.Style getBadgeStyle() {
            return this.badgeStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Function0<Unit> component5() {
            return this.onCardClick;
        }

        public final ProductInterest copy(int illustration, String badgeLabel, MfTag.Style badgeStyle, String value, Function0<Unit> onCardClick) {
            Intrinsics.checkNotNullParameter(badgeLabel, "badgeLabel");
            Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
            return new ProductInterest(illustration, badgeLabel, badgeStyle, value, onCardClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductInterest)) {
                return false;
            }
            ProductInterest productInterest = (ProductInterest) other;
            return this.illustration == productInterest.illustration && Intrinsics.areEqual(this.badgeLabel, productInterest.badgeLabel) && this.badgeStyle == productInterest.badgeStyle && Intrinsics.areEqual(this.value, productInterest.value) && Intrinsics.areEqual(this.onCardClick, productInterest.onCardClick);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.illustration) * 31) + this.badgeLabel.hashCode()) * 31) + this.badgeStyle.hashCode()) * 31) + this.value.hashCode()) * 31) + this.onCardClick.hashCode();
        }

        public String toString() {
            return "ProductInterest(illustration=" + this.illustration + ", badgeLabel=" + this.badgeLabel + ", badgeStyle=" + this.badgeStyle + ", value=" + this.value + ", onCardClick=" + this.onCardClick + ")";
        }

        public ProductInterest(int i, String badgeLabel, MfTag.Style badgeStyle, String value, Function0<Unit> onCardClick) {
            Intrinsics.checkNotNullParameter(badgeLabel, "badgeLabel");
            Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
            this.illustration = i;
            this.badgeLabel = badgeLabel;
            this.badgeStyle = badgeStyle;
            this.value = value;
            this.onCardClick = onCardClick;
        }

        public final String getBadgeLabel() {
            return this.badgeLabel;
        }

        public final MfTag.Style getBadgeStyle() {
            return this.badgeStyle;
        }

        public final int getIllustration() {
            return this.illustration;
        }

        public final Function0<Unit> getOnCardClick() {
            return this.onCardClick;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
