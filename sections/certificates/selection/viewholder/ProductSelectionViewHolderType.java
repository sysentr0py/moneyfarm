package com.moneyfarm.sections.certificates.selection.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ProductSelectionViewHolderType.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType;", "", "viewHolderTypeId", "", "<init>", "(I)V", "getViewHolderTypeId", "()I", "Header", "Certificate", "TalkToConsultant", "FaqList", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$Certificate;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$FaqList;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$Header;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$TalkToConsultant;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ProductSelectionViewHolderType {
    public static final int $stable = 0;
    private final int viewHolderTypeId;

    public /* synthetic */ ProductSelectionViewHolderType(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: ProductSelectionViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$Header;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header extends ProductSelectionViewHolderType {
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
            return -1837036625;
        }

        public String toString() {
            return "Header";
        }

        private Header() {
            super(0, null);
        }
    }

    private ProductSelectionViewHolderType(int i) {
        this.viewHolderTypeId = i;
    }

    public final int getViewHolderTypeId() {
        return this.viewHolderTypeId;
    }

    /* compiled from: ProductSelectionViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$Certificate;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Certificate extends ProductSelectionViewHolderType {
        public static final int $stable = 0;
        public static final Certificate INSTANCE = new Certificate();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Certificate)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -112624203;
        }

        public String toString() {
            return "Certificate";
        }

        private Certificate() {
            super(1, null);
        }
    }

    /* compiled from: ProductSelectionViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$TalkToConsultant;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TalkToConsultant extends ProductSelectionViewHolderType {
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
            return 1379057860;
        }

        public String toString() {
            return "TalkToConsultant";
        }

        private TalkToConsultant() {
            super(2, null);
        }
    }

    /* compiled from: ProductSelectionViewHolderType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType$FaqList;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolderType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FaqList extends ProductSelectionViewHolderType {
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
            return 1305948146;
        }

        public String toString() {
            return "FaqList";
        }

        private FaqList() {
            super(3, null);
        }
    }
}
