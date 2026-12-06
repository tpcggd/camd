package com.jl.camoverlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.List;

public class OverlayView extends View {
    private Paint boxPaint, textPaint;
    private List<RectF> boxes;

    public OverlayView(Context c) {
        super(c);
        setWillNotDraw(false);
        setBackgroundColor(Color.TRANSPARENT);

        boxPaint = new Paint();
        boxPaint.setColor(Color.rgb(0, 255, 0));
        boxPaint.setStyle(Paint.Style.STROKE);
        boxPaint.setStrokeWidth(4f);

        textPaint = new Paint();
        textPaint.setColor(Color.rgb(0, 255, 0));
        textPaint.setTextSize(36f);
        textPaint.setFakeBoldText(true);
    }

    public void updateBoxes(List<RectF> newBoxes) {
        this.boxes = newBoxes;
        postInvalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (boxes == null) return;

        for (int i = 0; i < boxes.size(); i++) {
            RectF r = boxes.get(i);
            
            // 映射到屏幕实际坐标
            float left = r.left * getWidth();
            float top = r.top * getHeight();
            float right = r.right * getWidth();
            float bottom = r.bottom * getHeight();

            canvas.drawRect(left, top, right, bottom, boxPaint);
            
            // 画四角准星
            float ext = 10f;
            canvas.drawLine(left, top, left + 30, top, boxPaint);
            canvas.drawLine(left, top, left, top + 30, boxPaint);
            
            // 文字
            canvas.drawText("TARGET " + (i+1), left, top - 10, textPaint);
        }
    }
}
