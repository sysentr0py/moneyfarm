package com.moneyfarm.sections.certificates.selection.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolderType;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "complexProduct", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;)V", "getComplexProduct", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "ComplexProduct", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionViewHolderModel extends AbsProductSelectViewHolderModel {
    public static final int $stable = 8;
    private final ComplexProduct complexProduct;

    public /* synthetic */ ProductSelectionViewHolderModel(ViewHolderState viewHolderState, ComplexProduct complexProduct, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : complexProduct);
    }

    public final ComplexProduct getComplexProduct() {
        return this.complexProduct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionViewHolderModel(ViewHolderState viewHolderState, ComplexProduct complexProduct) {
        super(viewHolderState, null, ProductSelectionViewHolderType.Certificate.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        this.complexProduct = complexProduct;
    }

    /* compiled from: ProductSelectionViewHolderModel.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003=>?By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0012HÆ\u0003J\u0017\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014HÆ\u0003J\u0091\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006@"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "", "id", "", "isin", "tags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "name", "subtitle", "returnsValue", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$ReturnsValue;", "capitalProtectionType", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;", "redemptionType", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "reserveDateText", "sortingDate", "Ljava/util/Date;", "onClickDiscover", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$ReturnsValue;Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;Ljava/lang/String;Ljava/util/Date;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getIsin", "getTags", "()Ljava/util/List;", "getName", "getSubtitle", "getReturnsValue", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$ReturnsValue;", "getCapitalProtectionType", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;", "getRedemptionType", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "getReserveDateText", "getSortingDate", "()Ljava/util/Date;", "getOnClickDiscover", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "CapitalProtectionType", "ReturnsValue", "RedemptionTypeContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ComplexProduct {
        public static final int $stable = 8;
        private final CapitalProtectionType capitalProtectionType;
        private final String id;
        private final String isin;
        private final String name;
        private final Function1<View, Unit> onClickDiscover;
        private final RedemptionTypeContent redemptionType;
        private final String reserveDateText;
        private final ReturnsValue returnsValue;
        private final Date sortingDate;
        private final String subtitle;
        private final List<UiModelTag> tags;

        public static /* synthetic */ ComplexProduct copy$default(ComplexProduct complexProduct, String str, String str2, List list, String str3, String str4, ReturnsValue returnsValue, CapitalProtectionType capitalProtectionType, RedemptionTypeContent redemptionTypeContent, String str5, Date date, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = complexProduct.id;
            }
            if ((i & 2) != 0) {
                str2 = complexProduct.isin;
            }
            if ((i & 4) != 0) {
                list = complexProduct.tags;
            }
            if ((i & 8) != 0) {
                str3 = complexProduct.name;
            }
            if ((i & 16) != 0) {
                str4 = complexProduct.subtitle;
            }
            if ((i & 32) != 0) {
                returnsValue = complexProduct.returnsValue;
            }
            if ((i & 64) != 0) {
                capitalProtectionType = complexProduct.capitalProtectionType;
            }
            if ((i & 128) != 0) {
                redemptionTypeContent = complexProduct.redemptionType;
            }
            if ((i & 256) != 0) {
                str5 = complexProduct.reserveDateText;
            }
            if ((i & 512) != 0) {
                date = complexProduct.sortingDate;
            }
            if ((i & 1024) != 0) {
                function1 = complexProduct.onClickDiscover;
            }
            Date date2 = date;
            Function1 function12 = function1;
            RedemptionTypeContent redemptionTypeContent2 = redemptionTypeContent;
            String str6 = str5;
            ReturnsValue returnsValue2 = returnsValue;
            CapitalProtectionType capitalProtectionType2 = capitalProtectionType;
            String str7 = str4;
            List list2 = list;
            return complexProduct.copy(str, str2, list2, str3, str7, returnsValue2, capitalProtectionType2, redemptionTypeContent2, str6, date2, function12);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component10, reason: from getter */
        public final Date getSortingDate() {
            return this.sortingDate;
        }

        public final Function1<View, Unit> component11() {
            return this.onClickDiscover;
        }

        /* renamed from: component2, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        public final List<UiModelTag> component3() {
            return this.tags;
        }

        /* renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component5, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component6, reason: from getter */
        public final ReturnsValue getReturnsValue() {
            return this.returnsValue;
        }

        /* renamed from: component7, reason: from getter */
        public final CapitalProtectionType getCapitalProtectionType() {
            return this.capitalProtectionType;
        }

        /* renamed from: component8, reason: from getter */
        public final RedemptionTypeContent getRedemptionType() {
            return this.redemptionType;
        }

        /* renamed from: component9, reason: from getter */
        public final String getReserveDateText() {
            return this.reserveDateText;
        }

        public final ComplexProduct copy(String id, String isin, List<UiModelTag> tags, String name, String subtitle, ReturnsValue returnsValue, CapitalProtectionType capitalProtectionType, RedemptionTypeContent redemptionType, String reserveDateText, Date sortingDate, Function1<? super View, Unit> onClickDiscover) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(isin, "isin");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(capitalProtectionType, "capitalProtectionType");
            Intrinsics.checkNotNullParameter(sortingDate, "sortingDate");
            return new ComplexProduct(id, isin, tags, name, subtitle, returnsValue, capitalProtectionType, redemptionType, reserveDateText, sortingDate, onClickDiscover);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComplexProduct)) {
                return false;
            }
            ComplexProduct complexProduct = (ComplexProduct) other;
            return Intrinsics.areEqual(this.id, complexProduct.id) && Intrinsics.areEqual(this.isin, complexProduct.isin) && Intrinsics.areEqual(this.tags, complexProduct.tags) && Intrinsics.areEqual(this.name, complexProduct.name) && Intrinsics.areEqual(this.subtitle, complexProduct.subtitle) && Intrinsics.areEqual(this.returnsValue, complexProduct.returnsValue) && Intrinsics.areEqual(this.capitalProtectionType, complexProduct.capitalProtectionType) && Intrinsics.areEqual(this.redemptionType, complexProduct.redemptionType) && Intrinsics.areEqual(this.reserveDateText, complexProduct.reserveDateText) && Intrinsics.areEqual(this.sortingDate, complexProduct.sortingDate) && Intrinsics.areEqual(this.onClickDiscover, complexProduct.onClickDiscover);
        }

        public int hashCode() {
            int hashCode = ((((((((this.id.hashCode() * 31) + this.isin.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.name.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            ReturnsValue returnsValue = this.returnsValue;
            int hashCode2 = (((hashCode + (returnsValue == null ? 0 : returnsValue.hashCode())) * 31) + this.capitalProtectionType.hashCode()) * 31;
            RedemptionTypeContent redemptionTypeContent = this.redemptionType;
            int hashCode3 = (hashCode2 + (redemptionTypeContent == null ? 0 : redemptionTypeContent.hashCode())) * 31;
            String str = this.reserveDateText;
            int hashCode4 = (((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.sortingDate.hashCode()) * 31;
            Function1<View, Unit> function1 = this.onClickDiscover;
            return hashCode4 + (function1 != null ? function1.hashCode() : 0);
        }

        public String toString() {
            return "ComplexProduct(id=" + this.id + ", isin=" + this.isin + ", tags=" + this.tags + ", name=" + this.name + ", subtitle=" + this.subtitle + ", returnsValue=" + this.returnsValue + ", capitalProtectionType=" + this.capitalProtectionType + ", redemptionType=" + this.redemptionType + ", reserveDateText=" + this.reserveDateText + ", sortingDate=" + this.sortingDate + ", onClickDiscover=" + this.onClickDiscover + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ComplexProduct(String id, String isin, List<UiModelTag> tags, String name, String subtitle, ReturnsValue returnsValue, CapitalProtectionType capitalProtectionType, RedemptionTypeContent redemptionTypeContent, String str, Date sortingDate, Function1<? super View, Unit> function1) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(isin, "isin");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(capitalProtectionType, "capitalProtectionType");
            Intrinsics.checkNotNullParameter(sortingDate, "sortingDate");
            this.id = id;
            this.isin = isin;
            this.tags = tags;
            this.name = name;
            this.subtitle = subtitle;
            this.returnsValue = returnsValue;
            this.capitalProtectionType = capitalProtectionType;
            this.redemptionType = redemptionTypeContent;
            this.reserveDateText = str;
            this.sortingDate = sortingDate;
            this.onClickDiscover = function1;
        }

        public final String getId() {
            return this.id;
        }

        public final String getIsin() {
            return this.isin;
        }

        public final List<UiModelTag> getTags() {
            return this.tags;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final ReturnsValue getReturnsValue() {
            return this.returnsValue;
        }

        public final CapitalProtectionType getCapitalProtectionType() {
            return this.capitalProtectionType;
        }

        public final RedemptionTypeContent getRedemptionType() {
            return this.redemptionType;
        }

        public final String getReserveDateText() {
            return this.reserveDateText;
        }

        public final Date getSortingDate() {
            return this.sortingDate;
        }

        public final Function1<View, Unit> getOnClickDiscover() {
            return this.onClickDiscover;
        }

        /* compiled from: ProductSelectionViewHolderModel.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;", "", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "None", "Protected", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType$None;", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType$Protected;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static abstract class CapitalProtectionType {
            public static final int $stable = 0;
            private final String label;

            public /* synthetic */ CapitalProtectionType(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* compiled from: ProductSelectionViewHolderModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType$None;", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class None extends CapitalProtectionType {
                public static final int $stable = 0;
                public static final None INSTANCE = new None();

                private None() {
                    super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16758getProductSelectionGsCardCapitalAtRiskJxLJQgU(), new MfSParam[0]), null);
                }
            }

            private CapitalProtectionType(String str) {
                this.label = str;
            }

            public final String getLabel() {
                return this.label;
            }

            /* compiled from: ProductSelectionViewHolderModel.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType$Protected;", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$CapitalProtectionType;", "value", "", "<init>", "(F)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Protected extends CapitalProtectionType {
                public static final int $stable = 0;

                public Protected(float f) {
                    super(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16759getProductSelectionGsCardCapitalProtectionJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(f), false, 2, null))), null);
                }
            }
        }

        /* compiled from: ProductSelectionViewHolderModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$ReturnsValue;", "", "label", "", "onClickInfo", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getLabel", "()Ljava/lang/String;", "getOnClickInfo", "()Lkotlin/jvm/functions/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ReturnsValue {
            public static final int $stable = 0;
            private final String label;
            private final Function1<View, Unit> onClickInfo;

            /* JADX WARN: Multi-variable type inference failed */
            public ReturnsValue(String label, Function1<? super View, Unit> onClickInfo) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClickInfo, "onClickInfo");
                this.label = label;
                this.onClickInfo = onClickInfo;
            }

            public final String getLabel() {
                return this.label;
            }

            public final Function1<View, Unit> getOnClickInfo() {
                return this.onClickInfo;
            }
        }

        /* compiled from: ProductSelectionViewHolderModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "", "typeLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "onClickInfo", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTypeLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getOnClickInfo", "()Lkotlin/jvm/functions/Function1;", "component1", "component1-JxLJQgU", "component2", "copy", "copy-rcJrKQc", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class RedemptionTypeContent {
            public static final int $stable = 0;
            private final Function1<View, Unit> onClickInfo;
            private final String typeLabel;

            public /* synthetic */ RedemptionTypeContent(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, function1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: copy-rcJrKQc$default, reason: not valid java name */
            public static /* synthetic */ RedemptionTypeContent m18449copyrcJrKQc$default(RedemptionTypeContent redemptionTypeContent, String str, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = redemptionTypeContent.typeLabel;
                }
                if ((i & 2) != 0) {
                    function1 = redemptionTypeContent.onClickInfo;
                }
                return redemptionTypeContent.m18451copyrcJrKQc(str, function1);
            }

            /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
            public final String getTypeLabel() {
                return this.typeLabel;
            }

            public final Function1<View, Unit> component2() {
                return this.onClickInfo;
            }

            /* renamed from: copy-rcJrKQc, reason: not valid java name */
            public final RedemptionTypeContent m18451copyrcJrKQc(String typeLabel, Function1<? super View, Unit> onClickInfo) {
                Intrinsics.checkNotNullParameter(typeLabel, "typeLabel");
                Intrinsics.checkNotNullParameter(onClickInfo, "onClickInfo");
                return new RedemptionTypeContent(typeLabel, onClickInfo, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RedemptionTypeContent)) {
                    return false;
                }
                RedemptionTypeContent redemptionTypeContent = (RedemptionTypeContent) other;
                return MfSSmithersKey.m12706equalsimpl0(this.typeLabel, redemptionTypeContent.typeLabel) && Intrinsics.areEqual(this.onClickInfo, redemptionTypeContent.onClickInfo);
            }

            public int hashCode() {
                return (MfSSmithersKey.m12707hashCodeimpl(this.typeLabel) * 31) + this.onClickInfo.hashCode();
            }

            public String toString() {
                return "RedemptionTypeContent(typeLabel=" + MfSSmithersKey.m12708toStringimpl(this.typeLabel) + ", onClickInfo=" + this.onClickInfo + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            private RedemptionTypeContent(String typeLabel, Function1<? super View, Unit> onClickInfo) {
                Intrinsics.checkNotNullParameter(typeLabel, "typeLabel");
                Intrinsics.checkNotNullParameter(onClickInfo, "onClickInfo");
                this.typeLabel = typeLabel;
                this.onClickInfo = onClickInfo;
            }

            public final Function1<View, Unit> getOnClickInfo() {
                return this.onClickInfo;
            }

            /* renamed from: getTypeLabel-JxLJQgU, reason: not valid java name */
            public final String m18452getTypeLabelJxLJQgU() {
                return this.typeLabel;
            }
        }
    }
}
