package com.moneyfarm.sections.dashboard.shared.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashboardViewHoldersDecoration.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001$Bl\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u0006\u00128\u0010\u000b\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R,\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015RC\u0010\u000b\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "getViewHolderType", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "getBottomOffset", "Lkotlin/Function2;", "currentItemType", "nextItemType", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getContext", "()Landroid/content/Context;", "getGetViewHolderType", "()Lkotlin/jvm/functions/Function1;", "getGetBottomOffset", "()Lkotlin/jvm/functions/Function2;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "position", "(Landroidx/recyclerview/widget/RecyclerView;I)Ljava/lang/Object;", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "Spacing", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DashboardViewHoldersDecoration<T> extends RecyclerView.ItemDecoration {
    public static final int $stable = 8;
    private final Context context;
    private final Function2<T, T, Spacing> getBottomOffset;
    private final Function1<Integer, T> getViewHolderType;

    public final Context getContext() {
        return this.context;
    }

    public final Function2<T, T, Spacing> getGetBottomOffset() {
        return this.getBottomOffset;
    }

    public final Function1<Integer, T> getGetViewHolderType() {
        return this.getViewHolderType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DashboardViewHoldersDecoration(Context context, Function1<? super Integer, ? extends T> getViewHolderType, Function2<? super T, ? super T, ? extends Spacing> getBottomOffset) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getViewHolderType, "getViewHolderType");
        Intrinsics.checkNotNullParameter(getBottomOffset, "getBottomOffset");
        this.context = context;
        this.getViewHolderType = getViewHolderType;
        this.getBottomOffset = getBottomOffset;
    }

    /* compiled from: DashboardViewHoldersDecoration.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "", "spacingRes", "", "<init>", "(I)V", "getSpacingRes", "()I", "None", "XXS", "XS", ExifInterface.LATITUDE_SOUTH, "M", "L", "XL", TypedValues.Custom.NAME, "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$Custom;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$L;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$M;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$None;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$S;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XL;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XS;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XXS;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Spacing {
        public static final int $stable = 0;
        private final int spacingRes;

        public /* synthetic */ Spacing(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$None;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class None extends Spacing {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1819287874;
            }

            public String toString() {
                return "None";
            }

            private None() {
                super(R.dimen.CommonMargin0, null);
            }
        }

        private Spacing(int i) {
            this.spacingRes = i;
        }

        public final int getSpacingRes() {
            return this.spacingRes;
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XXS;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class XXS extends Spacing {
            public static final int $stable = 0;
            public static final XXS INSTANCE = new XXS();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof XXS)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 751432233;
            }

            public String toString() {
                return "XXS";
            }

            private XXS() {
                super(R.dimen.CommonMargin8, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XS;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class XS extends Spacing {
            public static final int $stable = 0;
            public static final XS INSTANCE = new XS();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof XS)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -807044251;
            }

            public String toString() {
                return "XS";
            }

            private XS() {
                super(R.dimen.CommonMargin12, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$S;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class S extends Spacing {
            public static final int $stable = 0;
            public static final S INSTANCE = new S();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof S)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1965696343;
            }

            public String toString() {
                return ExifInterface.LATITUDE_SOUTH;
            }

            private S() {
                super(R.dimen.CommonMargin16, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$M;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class M extends Spacing {
            public static final int $stable = 0;
            public static final M INSTANCE = new M();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof M)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1965696349;
            }

            public String toString() {
                return "M";
            }

            private M() {
                super(R.dimen.CommonMargin24, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$L;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class L extends Spacing {
            public static final int $stable = 0;
            public static final L INSTANCE = new L();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof L)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1965696350;
            }

            public String toString() {
                return "L";
            }

            private L() {
                super(R.dimen.CommonMargin32, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$XL;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class XL extends Spacing {
            public static final int $stable = 0;
            public static final XL INSTANCE = new XL();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof XL)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -807044258;
            }

            public String toString() {
                return "XL";
            }

            private XL() {
                super(R.dimen.CommonMargin40, null);
            }
        }

        /* compiled from: DashboardViewHoldersDecoration.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing$Custom;", "Lcom/moneyfarm/sections/dashboard/shared/utils/DashboardViewHoldersDecoration$Spacing;", "spacingRes", "", "<init>", "(I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Custom extends Spacing {
            public static final int $stable = 0;

            public Custom(int i) {
                super(i, null);
            }
        }
    }

    private final T getViewHolderType(RecyclerView parent, int position) {
        RecyclerView.Adapter adapter;
        if (position >= 0) {
            RecyclerView.Adapter adapter2 = parent.getAdapter();
            if (position < (adapter2 != null ? adapter2.getGlobalSize() : 0) && (adapter = parent.getAdapter()) != null) {
                return this.getViewHolderType.invoke(Integer.valueOf(adapter.getItemViewType(position)));
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        T viewHolderType = getViewHolderType(parent, childAdapterPosition);
        if (viewHolderType == null) {
            outRect.setEmpty();
        } else {
            outRect.set(0, 0, 0, this.context.getResources().getDimensionPixelSize(this.getBottomOffset.invoke(viewHolderType, getViewHolderType(parent, childAdapterPosition + 1)).getSpacingRes()));
        }
    }
}
