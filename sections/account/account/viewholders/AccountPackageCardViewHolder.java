package com.moneyfarm.sections.account.account.viewholders;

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
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.account.account.models.AccountPackageViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountPackageCardViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/account/viewholders/AccountPackageCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/account/account/models/AccountPackageViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountPackageCardViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccountPackageCardViewHolder(ViewGroup parent) {
        super(new ComposeView(r2, null, 0, 6, null));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
    }

    public final void setItem(final AccountPackageViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() != ViewHolderState.READY) {
            return;
        }
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(238017017, true, new Function2() { // from class: com.moneyfarm.sections.account.account.viewholders.AccountPackageCardViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$2;
                item$lambda$2 = AccountPackageCardViewHolder.setItem$lambda$2(AccountPackageViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2(final AccountPackageViewHolderModel accountPackageViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C24@1128L630,24@1113L645:AccountPackageCardViewHolder.kt#392rzv");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(238017017, i, -1, "com.moneyfarm.sections.account.account.viewholders.AccountPackageCardViewHolder.setItem.<anonymous> (AccountPackageCardViewHolder.kt:24)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(952254461, true, new Function2() { // from class: com.moneyfarm.sections.account.account.viewholders.AccountPackageCardViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$2$lambda$1;
                    item$lambda$2$lambda$1 = AccountPackageCardViewHolder.setItem$lambda$2$lambda$1(AccountPackageViewHolderModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$2$lambda$1(AccountPackageViewHolderModel accountPackageViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C*26@1179L547:AccountPackageCardViewHolder.kt#392rzv");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952254461, i, -1, "com.moneyfarm.sections.account.account.viewholders.AccountPackageCardViewHolder.setItem.<anonymous>.<anonymous> (AccountPackageCardViewHolder.kt:25)");
            }
            ActionCardKt.ActionCard(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), new ActionCardInteraction.Chevron(accountPackageViewHolderModel.getOnClick()), new ActionCardImage.Left(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(accountPackageViewHolderModel.getImageRes())), false, 2, null), new ActionCardTitle.Medium(accountPackageViewHolderModel.getTitle(), false, 2, null), accountPackageViewHolderModel.getSubtitle(), null, null, null, null, composer, 0, 480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
