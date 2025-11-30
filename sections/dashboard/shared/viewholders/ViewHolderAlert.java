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
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderAlert.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAlert;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/dashboard/shared/models/AlertRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderAlert extends RecyclerView.ViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderAlert(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private ViewHolderAlert(Context context) {
        super(new ComposeView(context, null, 0, 6, null));
    }

    /* compiled from: ViewHolderAlert.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAlert$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAlert;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderAlert get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolderAlert(context, null);
        }
    }

    public final void setItem(final AlertRow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1537096421, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$1;
                item$lambda$1 = ViewHolderAlert.setItem$lambda$1(AlertRow.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$1(final AlertRow alertRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C22@866L410,22@851L425:ViewHolderAlert.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1537096421, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert.setItem.<anonymous> (ViewHolderAlert.kt:22)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-214513687, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$1$lambda$0;
                    item$lambda$1$lambda$0 = ViewHolderAlert.setItem$lambda$1$lambda$0(AlertRow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$1$lambda$0(AlertRow alertRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C23@884L378:ViewHolderAlert.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-214513687, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert.setItem.<anonymous>.<anonymous> (ViewHolderAlert.kt:23)");
            }
            AlertKt.Alert(alertRow.getTitle(), alertRow.getMessage(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), alertRow.getStyle(), alertRow.getCta(), alertRow.getShowBorder(), composer, AlertCta.$stable << 12, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
