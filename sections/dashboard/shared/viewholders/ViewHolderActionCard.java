package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderActionCard.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderActionCard;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "bind", "", "row", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderActionCard extends RecyclerView.ViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderActionCard(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private ViewHolderActionCard(Context context) {
        super(new ComposeView(context, null, 0, 6, null));
    }

    /* compiled from: ViewHolderActionCard.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderActionCard$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderActionCard;", "viewGroup", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderActionCard get(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolderActionCard(context, null);
        }
    }

    public final void bind(final ActionCardRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1014368897, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit bind$lambda$2;
                bind$lambda$2 = ViewHolderActionCard.bind$lambda$2(ActionCardRow.this, (Composer) obj, ((Integer) obj2).intValue());
                return bind$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$2(final ActionCardRow actionCardRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C22@893L564,22@878L579:ViewHolderActionCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1014368897, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard.bind.<anonymous> (ViewHolderActionCard.kt:22)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1681711997, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$2$lambda$1;
                    bind$lambda$2$lambda$1 = ViewHolderActionCard.bind$lambda$2$lambda$1(ActionCardRow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$2$lambda$1(ActionCardRow actionCardRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C*24@943L482:ViewHolderActionCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1681711997, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard.bind.<anonymous>.<anonymous> (ViewHolderActionCard.kt:23)");
            }
            ActionCardKt.ActionCard(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), actionCardRow.getInteraction(), actionCardRow.getImage(), actionCardRow.getTitle(), actionCardRow.getBody(), actionCardRow.getTags(), actionCardRow.getListItems(), actionCardRow.getCaption(), null, composer, 0, 256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
