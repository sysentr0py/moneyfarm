package com.moneyfarm.ds.composables;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Type;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BlurContent.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ds/composables/RenderScriptBlurEngine;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "renderScript", "Landroid/renderscript/RenderScript;", "kotlin.jvm.PlatformType", "scriptBlur", "Landroid/renderscript/ScriptIntrinsicBlur;", "outAllocationAndBitmap", "Lkotlin/Pair;", "Landroid/renderscript/Allocation;", "Landroid/graphics/Bitmap;", "blur", "bitmap", "radius", "", "ensureOutCreated", "width", "", "height", "type", "Landroid/renderscript/Type;", "dispose", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RenderScriptBlurEngine {
    private Pair<? extends Allocation, Bitmap> outAllocationAndBitmap;
    private final RenderScript renderScript;
    private final ScriptIntrinsicBlur scriptBlur;

    public RenderScriptBlurEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RenderScript create = RenderScript.create(context);
        this.renderScript = create;
        this.scriptBlur = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
    }

    public final Bitmap blur(Bitmap bitmap, float radius) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Allocation createFromBitmap = Allocation.createFromBitmap(this.renderScript, bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Type type = createFromBitmap.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Pair<Allocation, Bitmap> ensureOutCreated = ensureOutCreated(width, height, type);
        Allocation component1 = ensureOutCreated.component1();
        Bitmap component2 = ensureOutCreated.component2();
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.scriptBlur;
        scriptIntrinsicBlur.setRadius(radius);
        scriptIntrinsicBlur.setInput(createFromBitmap);
        scriptIntrinsicBlur.forEach(component1);
        component1.copyTo(component2);
        createFromBitmap.destroy();
        return component2;
    }

    public final Pair<Allocation, Bitmap> ensureOutCreated(int width, int height, Type type) {
        Allocation first;
        Intrinsics.checkNotNullParameter(type, "type");
        Pair pair = this.outAllocationAndBitmap;
        if (pair != null) {
            Bitmap bitmap = (Bitmap) pair.getSecond();
            if (bitmap.getWidth() == width && bitmap.getHeight() == height) {
                return pair;
            }
        }
        Pair<Allocation, Bitmap> pair2 = new Pair<>(Allocation.createTyped(this.renderScript, type), Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888));
        Pair<? extends Allocation, Bitmap> pair3 = this.outAllocationAndBitmap;
        if (pair3 != null && (first = pair3.getFirst()) != null) {
            first.destroy();
        }
        this.outAllocationAndBitmap = pair2;
        return pair2;
    }

    public final void dispose() {
        Allocation first;
        Pair<? extends Allocation, Bitmap> pair = this.outAllocationAndBitmap;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.destroy();
        }
        this.scriptBlur.destroy();
        this.renderScript.destroy();
    }
}
