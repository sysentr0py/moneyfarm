package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.DetailedCard;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DevOptsDesignSystemDetailedCardFragment.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemDetailedCardFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "loremIpsum", "", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemDetailedCardFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemDetailedCard;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    private final String loremIpsum() {
        return StringsKt.substringBefore$default(DSExtensionsKt.LOREM_IPSUM_LONG, FileUtils.HIDDEN_PREFIX, (String) null, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Full, Primary Cta");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = 2;
        DetailedCard detailedCard = new DetailedCard(context, null, i, 0 == true ? 1 : 0);
        detailedCard.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard.setTitle("Card title");
        detailedCard.setText(loremIpsum());
        detailedCard.setFooter("Card footer");
        detailedCard.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard.setCta(new DetailedCard.Cta.Primary("Button text", false, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$1$lambda$0((View) obj);
                return unit;
            }
        }, 2, null));
        Unit unit = Unit.INSTANCE;
        addContent(parent, detailedCard);
        addTitle(parent, "Full, Primary Cta full width");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DetailedCard detailedCard2 = new DetailedCard(context2, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard2.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard2.setTitle("Card title");
        detailedCard2.setText(loremIpsum());
        detailedCard2.setFooter("Card footer");
        detailedCard2.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard2.setCta(new DetailedCard.Cta.Primary("Button text", true, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit2;
                unit2 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$3$lambda$2((View) obj);
                return unit2;
            }
        }));
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, detailedCard2);
        addTitle(parent, "Full, Link Cta");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        DetailedCard detailedCard3 = new DetailedCard(context3, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard3.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard3.setTitle("Card title");
        detailedCard3.setText(loremIpsum());
        detailedCard3.setFooter("Card footer");
        detailedCard3.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard3.setCta(new DetailedCard.Cta.Link("Link text", new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit3;
                unit3 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$5$lambda$4((View) obj);
                return unit3;
            }
        }));
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, detailedCard3);
        addTitle(parent, "No footer, Primary Cta");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        DetailedCard detailedCard4 = new DetailedCard(context4, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard4.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard4.setTitle("Card title");
        detailedCard4.setText(loremIpsum());
        detailedCard4.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard4.setCta(new DetailedCard.Cta.Primary("Button text", false, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit4;
                unit4 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$7$lambda$6((View) obj);
                return unit4;
            }
        }, 2, null));
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, detailedCard4);
        addTitle(parent, "No footer, Primary Cta full width");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        DetailedCard detailedCard5 = new DetailedCard(context5, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard5.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard5.setTitle("Card title");
        detailedCard5.setText(loremIpsum());
        detailedCard5.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard5.setCta(new DetailedCard.Cta.Primary("Button text", true, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit5;
                unit5 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$9$lambda$8((View) obj);
                return unit5;
            }
        }));
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, detailedCard5);
        addTitle(parent, "No footer, Link Cta");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        DetailedCard detailedCard6 = new DetailedCard(context6, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard6.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard6.setTitle("Card title");
        detailedCard6.setText(loremIpsum());
        detailedCard6.setIllustration(R.drawable.ic_padlock_closed);
        detailedCard6.setCta(new DetailedCard.Cta.Link("Link text", new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit6;
                unit6 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$11$lambda$10((View) obj);
                return unit6;
            }
        }));
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, detailedCard6);
        addTitle(parent, "No illustration, Primary Cta");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        DetailedCard detailedCard7 = new DetailedCard(context7, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard7.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard7.setTitle("Card title");
        detailedCard7.setText(loremIpsum());
        detailedCard7.setCta(new DetailedCard.Cta.Primary("Button text", false, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit7;
                unit7 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$13$lambda$12((View) obj);
                return unit7;
            }
        }, 2, null));
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, detailedCard7);
        addTitle(parent, "No illustration, Primary Cta full width");
        Context context8 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        DetailedCard detailedCard8 = new DetailedCard(context8, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard8.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard8.setTitle("Card title");
        detailedCard8.setText(loremIpsum());
        detailedCard8.setCta(new DetailedCard.Cta.Primary("Button text", true, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit8;
                unit8 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$15$lambda$14((View) obj);
                return unit8;
            }
        }));
        Unit unit8 = Unit.INSTANCE;
        addContent(parent, detailedCard8);
        addTitle(parent, "No illustration, Link Cta");
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        DetailedCard detailedCard9 = new DetailedCard(context9, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard9.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard9.setTitle("Card title");
        detailedCard9.setText(loremIpsum());
        detailedCard9.setCta(new DetailedCard.Cta.Link("Link text", new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemDetailedCardFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit9;
                unit9 = DevOptsDesignSystemDetailedCardFragment.setup$lambda$30$lambda$17$lambda$16((View) obj);
                return unit9;
            }
        }));
        Unit unit9 = Unit.INSTANCE;
        addContent(parent, detailedCard9);
        addTitle(parent, "Multi-lines tags, No Cta");
        Context context10 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        DetailedCard detailedCard10 = new DetailedCard(context10, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard10.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null), new UiModelTag("Feature Primary", TagView.Style.FeaturePrimary.INSTANCE, null, null, 12, null), new UiModelTag("Feature Secondary", TagView.Style.FeatureSecondary.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Positive", TagView.Style.Positive.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard10.setTitle("Card title");
        detailedCard10.setText(loremIpsum());
        detailedCard10.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit10 = Unit.INSTANCE;
        addContent(parent, detailedCard10);
        addTitle(parent, "Multi-lines tags, No Cta, No illustration");
        Context context11 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
        DetailedCard detailedCard11 = new DetailedCard(context11, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard11.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null), new UiModelTag("Feature Primary", TagView.Style.FeaturePrimary.INSTANCE, null, null, 12, null), new UiModelTag("Feature Secondary", TagView.Style.FeatureSecondary.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Positive", TagView.Style.Positive.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard11.setTitle("Card title");
        detailedCard11.setText(loremIpsum());
        Unit unit11 = Unit.INSTANCE;
        addContent(parent, detailedCard11);
        addTitle(parent, "No tags, No Cta");
        Context context12 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
        DetailedCard detailedCard12 = new DetailedCard(context12, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard12.setTitle("Card title");
        detailedCard12.setText(loremIpsum());
        detailedCard12.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit12 = Unit.INSTANCE;
        addContent(parent, detailedCard12);
        addTitle(parent, "No tags, No Cta, No illustration");
        Context context13 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
        DetailedCard detailedCard13 = new DetailedCard(context13, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard13.setTitle("Card title");
        detailedCard13.setText(loremIpsum());
        Unit unit13 = Unit.INSTANCE;
        addContent(parent, detailedCard13);
        addTitle(parent, "Long title, No Cta");
        Context context14 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
        DetailedCard detailedCard14 = new DetailedCard(context14, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard14.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard14.setTitle("Card with veeeeeery very very very very very very very very very long title");
        detailedCard14.setText(loremIpsum());
        detailedCard14.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit14 = Unit.INSTANCE;
        addContent(parent, detailedCard14);
        addTitle(parent, "Long title, No Cta, No illustration");
        Context context15 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
        DetailedCard detailedCard15 = new DetailedCard(context15, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard15.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard15.setTitle("Card with veeeeeery very very very very very very very very very long title");
        detailedCard15.setText(loremIpsum());
        Unit unit15 = Unit.INSTANCE;
        addContent(parent, detailedCard15);
        addTitle(parent, "No title, No Cta");
        Context context16 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
        DetailedCard detailedCard16 = new DetailedCard(context16, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard16.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard16.setText(loremIpsum());
        detailedCard16.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit16 = Unit.INSTANCE;
        addContent(parent, detailedCard16);
        addTitle(parent, "No title, No Cta, No illustration");
        Context context17 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
        DetailedCard detailedCard17 = new DetailedCard(context17, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard17.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard17.setText(loremIpsum());
        Unit unit17 = Unit.INSTANCE;
        addContent(parent, detailedCard17);
        addTitle(parent, "Long text, No Cta");
        Context context18 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
        DetailedCard detailedCard18 = new DetailedCard(context18, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard18.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard18.setTitle("Card title");
        detailedCard18.setText(DSExtensionsKt.LOREM_IPSUM_LONG);
        detailedCard18.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit18 = Unit.INSTANCE;
        addContent(parent, detailedCard18);
        addTitle(parent, "Long text, No Cta, No illustration");
        Context context19 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
        DetailedCard detailedCard19 = new DetailedCard(context19, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard19.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard19.setTitle("Card title");
        detailedCard19.setText(DSExtensionsKt.LOREM_IPSUM_LONG);
        Unit unit19 = Unit.INSTANCE;
        addContent(parent, detailedCard19);
        addTitle(parent, "No text, No Cta");
        Context context20 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context20, "getContext(...)");
        DetailedCard detailedCard20 = new DetailedCard(context20, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard20.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard20.setTitle("Card title");
        detailedCard20.setIllustration(R.drawable.ic_padlock_closed);
        Unit unit20 = Unit.INSTANCE;
        addContent(parent, detailedCard20);
        addTitle(parent, "No text, No Cta, No illustration");
        Context context21 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context21, "getContext(...)");
        DetailedCard detailedCard21 = new DetailedCard(context21, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        detailedCard21.setTags(new UiModelTag("Info", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Neutral", TagView.Style.Neutral.INSTANCE, HugeIcons.INSTANCE.getIcon("clock-01"), null, 8, null), new UiModelTag("Tip", TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null));
        detailedCard21.setTitle("Card title");
        Unit unit21 = Unit.INSTANCE;
        addContent(parent, detailedCard21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$1$lambda$0(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$3$lambda$2(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$5$lambda$4(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$7$lambda$6(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$9$lambda$8(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$11$lambda$10(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$13$lambda$12(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$15$lambda$14(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$30$lambda$17$lambda$16(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
