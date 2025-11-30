package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BannerKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPromoBannerViewHolderModel;
import com.moneyfarm.ui.models.ImageModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPromoBannerViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPromoBannerViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioPromoBannerViewHolder extends AbsPortfolioViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioPromoBannerViewHolder(Context context, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewGroup);
    }

    private PortfolioPromoBannerViewHolder(Context context, ViewGroup viewGroup) {
        super(new ComposeView(context, null, 0, 6, null), viewGroup);
    }

    /* compiled from: PortfolioPromoBannerViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPromoBannerViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPromoBannerViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioPromoBannerViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new PortfolioPromoBannerViewHolder(context, parent, null);
        }
    }

    public final void setItem(PortfolioPromoBannerViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        final PortfolioPromoBannerViewHolderModel.Content content = item.getContent();
        if (content == null) {
            return;
        }
        View content2 = getContent();
        Intrinsics.checkNotNull(content2, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) content2).setContent(ComposableLambdaKt.composableLambdaInstance(-1216261638, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$3$lambda$2;
                item$lambda$3$lambda$2 = PortfolioPromoBannerViewHolder.setItem$lambda$3$lambda$2(PortfolioPromoBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$3$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2(final PortfolioPromoBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1347L1185,34@1332L1200:PortfolioPromoBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1216261638, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder.setItem.<anonymous>.<anonymous> (PortfolioPromoBannerViewHolder.kt:34)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1071418622, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$3$lambda$2$lambda$1;
                    item$lambda$3$lambda$2$lambda$1 = PortfolioPromoBannerViewHolder.setItem$lambda$3$lambda$2$lambda$1(PortfolioPromoBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$3$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2$lambda$1(final PortfolioPromoBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C35@1385L1129,35@1369L1145:PortfolioPromoBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1071418622, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioPromoBannerViewHolder.kt:35)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1137332766, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$3$lambda$2$lambda$1$lambda$0;
                    item$lambda$3$lambda$2$lambda$1$lambda$0 = PortfolioPromoBannerViewHolder.setItem$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioPromoBannerViewHolderModel.Content.this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$3$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioPromoBannerViewHolderModel.Content content, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1434L7,37@1466L1026:PortfolioPromoBannerViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1137332766, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPromoBannerViewHolder.kt:36)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(content.m20352getTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(content.m20351getDescriptionJxLJQgU(), new MfSParam[0]);
            ImageModel image = content.getImage();
            ImageModel.Drawable drawable = image instanceof ImageModel.Drawable ? (ImageModel.Drawable) image : null;
            Integer valueOf = drawable != null ? Integer.valueOf(drawable.m21355unboximpl()) : null;
            ImageModel image2 = content.getImage();
            String m21362unboximpl = image2 instanceof ImageModel.Remote ? ((ImageModel.Remote) image2).m21362unboximpl() : null;
            if (m21362unboximpl == null) {
                m21362unboximpl = null;
            }
            BannerKt.Banner(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() + Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), 7, null), mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, valueOf, m21362unboximpl, content.getOnDismissBanner(), new LinkSimpleModel(smithersContext.mo10998smithersCeaDx_A(content.m20350getCtaLabelJxLJQgU(), new MfSParam[0]), false, false, new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("arrow-right-02")), null, content.getOnCtaClick(), 22, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
