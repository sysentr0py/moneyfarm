package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecurringPlanBannerViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "content", "Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getContent", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;", "Content", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioRecurringPlanBannerViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final Content content;

    public /* synthetic */ PortfolioRecurringPlanBannerViewHolderModel(Content content, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Content.INSTANCE.empty$app_playStoreRelease() : content, viewHolderState);
    }

    public final Content getContent() {
        return this.content;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecurringPlanBannerViewHolderModel(Content content, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.RecurringPlanBanner, "portfolio-recurring-plan-banner", PortfolioDetailCardType.RecurringPlanBanner, null, null, null, 96, null);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(state, "state");
        this.content = content;
    }

    /* compiled from: PortfolioRecurringPlanBannerViewHolderModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;", "", "title", "", "description", "button", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "onDismiss", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getButton", "()Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Content {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ButtonSimpleModel button;
        private final String description;
        private final Function0<Unit> onDismiss;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Content copy$default(Content content, String str, String str2, ButtonSimpleModel buttonSimpleModel, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = content.title;
            }
            if ((i & 2) != 0) {
                str2 = content.description;
            }
            if ((i & 4) != 0) {
                buttonSimpleModel = content.button;
            }
            if ((i & 8) != 0) {
                function0 = content.onDismiss;
            }
            return content.copy(str, str2, buttonSimpleModel, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component3, reason: from getter */
        public final ButtonSimpleModel getButton() {
            return this.button;
        }

        public final Function0<Unit> component4() {
            return this.onDismiss;
        }

        public final Content copy(String title, String description, ButtonSimpleModel button, Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            return new Content(title, description, button, onDismiss);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.areEqual(this.title, content.title) && Intrinsics.areEqual(this.description, content.description) && Intrinsics.areEqual(this.button, content.button) && Intrinsics.areEqual(this.onDismiss, content.onDismiss);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.button.hashCode()) * 31) + this.onDismiss.hashCode();
        }

        public String toString() {
            return "Content(title=" + this.title + ", description=" + this.description + ", button=" + this.button + ", onDismiss=" + this.onDismiss + ")";
        }

        /* compiled from: PortfolioRecurringPlanBannerViewHolderModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content$Companion;", "", "<init>", "()V", "empty", "Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringPlanBannerViewHolderModel$Content;", "empty$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Content empty$app_playStoreRelease() {
                return new Content("", "", new ButtonSimpleModel("", false, false, null, ButtonSimpleSize.Default.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel$Content$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                }, 14, null), new Function0() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel$Content$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                });
            }
        }

        public Content(String title, String description, ButtonSimpleModel button, Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.title = title;
            this.description = description;
            this.button = button;
            this.onDismiss = onDismiss;
        }

        public final ButtonSimpleModel getButton() {
            return this.button;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Function0<Unit> getOnDismiss() {
            return this.onDismiss;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
