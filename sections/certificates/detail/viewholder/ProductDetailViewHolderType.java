package com.moneyfarm.sections.certificates.detail.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ProductDetailViewHolderType.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "", "id", "", "<init>", "(I)V", "getId", "()I", "InfoBar", "Header", "Specifications", "Features", "TalkToConsultant", "FaqList", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$FaqList;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Features;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Header;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$InfoBar;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Specifications;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$TalkToConsultant;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ProductDetailViewHolderType {
    public static final int $stable = 0;
    private final int id;

    public /* synthetic */ ProductDetailViewHolderType(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$InfoBar;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InfoBar extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final InfoBar INSTANCE = new InfoBar();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoBar)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1893601557;
        }

        public String toString() {
            return "InfoBar";
        }

        private InfoBar() {
            super(0, null);
        }
    }

    private ProductDetailViewHolderType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Header;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final Header INSTANCE = new Header();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -236730521;
        }

        public String toString() {
            return "Header";
        }

        private Header() {
            super(1, null);
        }
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Specifications;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Specifications extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final Specifications INSTANCE = new Specifications();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Specifications)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1362053802;
        }

        public String toString() {
            return "Specifications";
        }

        private Specifications() {
            super(2, null);
        }
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$Features;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Features extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final Features INSTANCE = new Features();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Features)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 959838871;
        }

        public String toString() {
            return "Features";
        }

        private Features() {
            super(3, null);
        }
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$TalkToConsultant;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TalkToConsultant extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final TalkToConsultant INSTANCE = new TalkToConsultant();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TalkToConsultant)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1913140860;
        }

        public String toString() {
            return "TalkToConsultant";
        }

        private TalkToConsultant() {
            super(4, null);
        }
    }

    /* compiled from: ProductDetailViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType$FaqList;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FaqList extends ProductDetailViewHolderType {
        public static final int $stable = 0;
        public static final FaqList INSTANCE = new FaqList();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FaqList)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -624170182;
        }

        public String toString() {
            return "FaqList";
        }

        private FaqList() {
            super(5, null);
        }
    }
}
