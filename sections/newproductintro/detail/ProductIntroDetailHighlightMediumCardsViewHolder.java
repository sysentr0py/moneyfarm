package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailHighlightMediumCardsBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailHighlightMediumCardsViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailHighlightMediumCardsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailHighlightMediumCardsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailHighlightMediumCardsBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$HighlightMediumCards;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailHighlightMediumCardsViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductIntroDetailHighlightMediumCardsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailHighlightMediumCardsViewHolder(EntryProductIntroDetailHighlightMediumCardsBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(ProductIntro.HighlightMediumCards data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.header.getRoot().setText(data.getHeader());
        this.binding.cards.removeAllViews();
        for (final Object obj : data.getCards()) {
            if (obj instanceof ProductIntro.MediumCardItem) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InfoSmallCard infoSmallCard = null;
                InfoMediumCard infoMediumCard = new InfoMediumCard(context, null, 2, null);
                ProductIntro.MediumCardItem mediumCardItem = (ProductIntro.MediumCardItem) obj;
                infoMediumCard.setTitle(mediumCardItem.getTitle());
                infoMediumCard.setSubtitle(mediumCardItem.getSubtitle());
                Integer illustration = mediumCardItem.getIllustration();
                if (illustration != null) {
                    infoMediumCard.setIllustration(illustration.intValue());
                }
                infoMediumCard.setItems(mediumCardItem.getCardListItems());
                infoMediumCard.setCta(mediumCardItem.getCta());
                ProductIntro.MediumCardItem.FooterItem footerItem = mediumCardItem.getFooterItem();
                if (footerItem instanceof ProductIntro.MediumCardItem.FooterItem.PlainText) {
                    TextView textView = new TextView(this.itemView.getContext());
                    textView.setText(((ProductIntro.MediumCardItem.FooterItem.PlainText) mediumCardItem.getFooterItem()).getText());
                    DSExtensionsKt.setTextStyle(textView, Integer.valueOf(R.style.Body2));
                    DSExtensionsKt.setTextColorRes(textView, R.color.TextParagraphLight);
                    infoSmallCard = textView;
                } else if (footerItem instanceof ProductIntro.MediumCardItem.FooterItem.SmallCard) {
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    InfoSmallCard infoSmallCard2 = new InfoSmallCard(context2, null, 0, 6, null);
                    ProductIntro.SmallCardItem item = ((ProductIntro.MediumCardItem.FooterItem.SmallCard) mediumCardItem.getFooterItem()).getItem();
                    infoSmallCard2.setStyle(InfoSmallCard.Style.Primary);
                    infoSmallCard2.setTitle(item.getTitle());
                    infoSmallCard2.setText(item.getText());
                    infoSmallCard2.setIllustration(item.getIllustration());
                    InfoSmallCard.setLinkCTA$default(infoSmallCard2, item.getCtaText(), null, null, item.getCtaAction(), 6, null);
                    infoSmallCard = infoSmallCard2;
                }
                infoMediumCard.setFooterView(infoSmallCard);
                this.binding.cards.addView(infoMediumCard);
            } else if (obj instanceof ActionCardRow) {
                LinearLayout linearLayout = this.binding.cards;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ComposeView composeView = new ComposeView(context3, null, 0, 6, null);
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1898371370, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailHighlightMediumCardsViewHolder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit bind$lambda$9$lambda$8$lambda$7;
                        bind$lambda$9$lambda$8$lambda$7 = ProductIntroDetailHighlightMediumCardsViewHolder.bind$lambda$9$lambda$8$lambda$7(obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return bind$lambda$9$lambda$8$lambda$7;
                    }
                }));
                linearLayout.addView(composeView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$9$lambda$8$lambda$7(final Object obj, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2972L674,61@2957L689:ProductIntroDetailHighlightMediumCardsViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1898371370, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailHighlightMediumCardsViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (ProductIntroDetailHighlightMediumCardsViewHolder.kt:61)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-76271962, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailHighlightMediumCardsViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit bind$lambda$9$lambda$8$lambda$7$lambda$6;
                    bind$lambda$9$lambda$8$lambda$7$lambda$6 = ProductIntroDetailHighlightMediumCardsViewHolder.bind$lambda$9$lambda$8$lambda$7$lambda$6(obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return bind$lambda$9$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$9$lambda$8$lambda$7$lambda$6(Object obj, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C*63@3053L529:ProductIntroDetailHighlightMediumCardsViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76271962, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailHighlightMediumCardsViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroDetailHighlightMediumCardsViewHolder.kt:62)");
            }
            ActionCardRow actionCardRow = (ActionCardRow) obj;
            ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), actionCardRow.getInteraction(), actionCardRow.getImage(), actionCardRow.getTitle(), actionCardRow.getBody(), actionCardRow.getTags(), actionCardRow.getListItems(), actionCardRow.getCaption(), null, composer, 6, 256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
