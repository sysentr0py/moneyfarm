package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.Bubble;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemBubbleFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemBubbleFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemBubbleFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemBubble;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Title + markdown");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Bubble bubble = new Bubble(context, null, 0, 6, null);
        bubble.setTitle("Hello, thanks for signing up!");
        bubble.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit = Unit.INSTANCE;
        addContent(parent, bubble);
        addTitle(parent, "Title only");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Bubble bubble2 = new Bubble(context2, null, 0, 6, null);
        bubble2.setTitle("Hello, thanks for signing up!");
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, bubble2);
        addTitle(parent, "Markdown only");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Bubble bubble3 = new Bubble(context3, null, 0, 6, null);
        bubble3.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, bubble3);
        addTitle(parent, "Title + markdown + FemaleCRM");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        Bubble bubble4 = new Bubble(context4, null, 0, 6, null);
        bubble4.setAvatar(Bubble.Avatar.FemaleCRM);
        bubble4.setTitle("Hello, thanks for signing up!");
        bubble4.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, bubble4);
        addTitle(parent, "Title + markdown + MaleCRM");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        Bubble bubble5 = new Bubble(context5, null, 0, 6, null);
        bubble5.setAvatar(Bubble.Avatar.MaleCRM);
        bubble5.setTitle("Hello, thanks for signing up!");
        bubble5.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, bubble5);
        addTitle(parent, "Title + markdown + FemaleAvatar");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        Bubble bubble6 = new Bubble(context6, null, 0, 6, null);
        bubble6.setAvatar(Bubble.Avatar.FemaleAvatar);
        bubble6.setTitle("Hello, thanks for signing up!");
        bubble6.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, bubble6);
        addTitle(parent, "Title + markdown + MaleAvatar1");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        Bubble bubble7 = new Bubble(context7, null, 0, 6, null);
        bubble7.setAvatar(Bubble.Avatar.MaleAvatar1);
        bubble7.setTitle("Hello, thanks for signing up!");
        bubble7.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, bubble7);
        addTitle(parent, "Title + markdown + MaleAvatar2");
        Context context8 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        Bubble bubble8 = new Bubble(context8, null, 0, 6, null);
        bubble8.setAvatar(Bubble.Avatar.MaleAvatar2);
        bubble8.setTitle("Hello, thanks for signing up!");
        bubble8.setMarkdown("I’m Bob. Let's get to know more about you and *discover* your **investor profile**.");
        Unit unit8 = Unit.INSTANCE;
        addContent(parent, bubble8);
    }
}
