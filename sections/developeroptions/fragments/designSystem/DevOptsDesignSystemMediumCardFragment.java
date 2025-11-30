package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemMediumCardFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J%\u0010\f\u001a\u00020\r*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemMediumCardFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "createCard", "Lcom/moneyfarm/ui/InfoMediumCard;", "Landroid/content/Context;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemMediumCardFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemMediumCard;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$1$lambda$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$13$lambda$10(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$13$lambda$11(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$13$lambda$12(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$15$lambda$14(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$17$lambda$16(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$19$lambda$18(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$21$lambda$20(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$3$lambda$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$5$lambda$4(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$7$lambda$6(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$22$lambda$9$lambda$8(View view) {
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Medium Card Link Cta");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addContent(parent, createCard(context, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$1((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card no subtitle + 1 short item");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        addContent(parent, createCard(context2, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$3((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card no subtitle + 1 long item");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        addContent(parent, createCard(context3, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$5((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card Primary Cta");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        addContent(parent, createCard(context4, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$7((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card 2 items");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        addContent(parent, createCard(context5, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$9((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card Ghost Cta");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        addContent(parent, createCard(context6, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$13((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card without items");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        addContent(parent, createCard(context7, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$15((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card without illustration");
        Context context8 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        addContent(parent, createCard(context8, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$17((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card without subtitle");
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        addContent(parent, createCard(context9, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$19((InfoMediumCard) obj);
                return unit;
            }
        }));
        addTitle(parent, "Medium Card without title");
        Context context10 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        addContent(parent, createCard(context10, new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$21((InfoMediumCard) obj);
                return unit;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$1(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 1", null, 22, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 2", null, 22, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 3", null, 22, null)}));
        createCard.setCta(new InfoMediumCard.CallToAction.Link("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$1$lambda$0(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$3(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTags(CollectionsKt.listOf((Object[]) new UiModelTag[]{new UiModelTag("aaaaaa", TagView.Style.Esg.INSTANCE, HugeIcons.INSTANCE.getIcon("look-left"), null, 8, null), new UiModelTag("8uf21", TagView.Style.Info.INSTANCE, null, null, 12, null)}));
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf(new InfoMediumCard.Item(null, 0, 0, "Generate a fixed interest.", null, 22, null)));
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$3$lambda$2(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$5(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf(new InfoMediumCard.Item(null, 0, 0, "Generate a fixed interest very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very very above a standard bank deposit rate.", null, 22, null)));
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$5$lambda$4(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$7(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 1", null, 22, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 2", null, 22, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 3", null, 22, null)}));
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$7$lambda$6(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$9(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 2", null, 22, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 3", null, 22, null)}));
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$9$lambda$8(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$13(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.DEFAULT.INSTANCE);
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setItems(CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 1", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$13$lambda$10(view);
            }
        }, 6, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 2", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$13$lambda$11(view);
            }
        }, 6, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("clock-01"))), 0, 0, "Test 3", null, 22, null)}));
        createCard.setCta(new InfoMediumCard.CallToAction.Secondary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$13$lambda$12(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$15(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setStyle(InfoMediumCard.Style.TERTIARY.INSTANCE);
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$15$lambda$14(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$17(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.TERTIARY.INSTANCE);
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$17$lambda$16(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$19(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setTitle("Fixed Rate Notes - 5 years");
        createCard.setIllustration(R.drawable.product_illustration_gia_large);
        createCard.setStyle(InfoMediumCard.Style.TERTIARY.INSTANCE);
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$19$lambda$18(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$22$lambda$21(InfoMediumCard createCard) {
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.setSubtitle("Generate a fixed interest above a standard bank deposit rate.");
        createCard.setStyle(InfoMediumCard.Style.TERTIARY.INSTANCE);
        createCard.setCta(new InfoMediumCard.CallToAction.Primary("CTA", false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMediumCardFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMediumCardFragment.setup$lambda$22$lambda$21$lambda$20(view);
            }
        }, 2, null));
        return Unit.INSTANCE;
    }

    private final InfoMediumCard createCard(Context context, Function1<? super InfoMediumCard, Unit> function1) {
        InfoMediumCard infoMediumCard = new InfoMediumCard(context, null, 2, null);
        function1.invoke(infoMediumCard);
        return infoMediumCard;
    }
}
