package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.entities.CuratedContentEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableBanner.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "", "<init>", "()V", "AdviceAndExecutionBanner", "CuratedContentBanner", "ESGBanner", "IsaCashBanner", "JISAStoryBanner", "LifeInsuranceBanner", "LiquidityPlusBanner", "RecurringInvestmentBanner", "ShareInvestingBanner", "TaxCountdownBanner", "ThematicInvestingBanner", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$AdviceAndExecutionBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$CuratedContentBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ESGBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$IsaCashBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$JISAStoryBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$LifeInsuranceBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$LiquidityPlusBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$RecurringInvestmentBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ShareInvestingBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$TaxCountdownBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ThematicInvestingBanner;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ScrollableBanner {
    public static final int $stable = 0;

    public /* synthetic */ ScrollableBanner(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$AdviceAndExecutionBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AdviceAndExecutionBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdviceAndExecutionBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    private ScrollableBanner() {
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R,\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$CuratedContentBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "title", "", "curatedContentEntity", "Lcom/moneyfarm/core/entities/CuratedContentEntity;", "onDismiss", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/core/entities/CuratedContentEntity;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getCuratedContentEntity", "()Lcom/moneyfarm/core/entities/CuratedContentEntity;", "getOnDismiss", "()Lkotlin/jvm/functions/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class CuratedContentBanner extends ScrollableBanner {
        public static final int $stable = 0;
        private final CuratedContentEntity curatedContentEntity;
        private final Function1<CuratedContentEntity, Unit> onDismiss;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CuratedContentBanner(String title, CuratedContentEntity curatedContentEntity, Function1<? super CuratedContentEntity, Unit> onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(curatedContentEntity, "curatedContentEntity");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.title = title;
            this.curatedContentEntity = curatedContentEntity;
            this.onDismiss = onDismiss;
        }

        public final CuratedContentEntity getCuratedContentEntity() {
            return this.curatedContentEntity;
        }

        public final Function1<CuratedContentEntity, Unit> getOnDismiss() {
            return this.onDismiss;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ESGBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ESGBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ESGBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$IsaCashBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class IsaCashBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsaCashBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$JISAStoryBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class JISAStoryBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JISAStoryBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$LifeInsuranceBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class LifeInsuranceBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LifeInsuranceBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$LiquidityPlusBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class LiquidityPlusBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LiquidityPlusBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$RecurringInvestmentBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class RecurringInvestmentBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecurringInvestmentBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ShareInvestingBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ShareInvestingBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareInvestingBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$TaxCountdownBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "daysLeft", "", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getDaysLeft", "()I", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class TaxCountdownBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final int daysLeft;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaxCountdownBanner(int i, View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.daysLeft = i;
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final int getDaysLeft() {
            return this.daysLeft;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: ScrollableBanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$ThematicInvestingBanner;", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "<init>", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getOnClick", "()Landroid/view/View$OnClickListener;", "getOnDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ThematicInvestingBanner extends ScrollableBanner {
        public static final int $stable = 8;
        private final View.OnClickListener onClick;
        private final View.OnClickListener onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThematicInvestingBanner(View.OnClickListener onClick, View.OnClickListener onDismiss) {
            super(null);
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onClick = onClick;
            this.onDismiss = onDismiss;
        }

        public final View.OnClickListener getOnClick() {
            return this.onClick;
        }

        public final View.OnClickListener getOnDismiss() {
            return this.onDismiss;
        }
    }
}
